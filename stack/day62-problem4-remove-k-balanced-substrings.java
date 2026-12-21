// Day 62 Problem 4: Remove K-Balanced Substrings (LC 3703) - Medium
// Problem (Hinglish): k-balanced = k '(' ke baad k ')' (k=2: "(())").
// Aisi substrings baar-baar hatao, nayi bane to wo bhi.
// Approach (Hinglish): Run-length stack [char, count]. ')' run ka
// count exactly k ho aur neeche '(' run >= k ho to ')' run pop karo,
// '(' run se k ghata do (0 ho to wo bhi pop).
// Time: O(n), Space: O(n)
// Key learning: Runs ko count se compress karo, pattern check O(1).
import java.util.*;

class Solution {
    public String removeSubstring(String s, int k) {
        Deque<int[]> stack = new ArrayDeque<>(); // {char, count}
        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek()[0] == c) {
                stack.peek()[1]++;
            } else {
                stack.push(new int[]{c, 1});
            }
            if (c == ')' && stack.size() >= 2 && stack.peek()[1] == k) {
                int[] closeRun = stack.pop();
                int[] openRun = stack.peek();
                if (openRun[0] == '(' && openRun[1] >= k) {
                    openRun[1] -= k;
                    if (openRun[1] == 0) stack.pop();
                } else {
                    stack.push(closeRun); // pattern nahi bana, wapas rakho
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        Iterator<int[]> it = stack.descendingIterator(); // neeche se upar
        while (it.hasNext()) {
            int[] run = it.next();
            for (int i = 0; i < run[1]; i++) ans.append((char) run[0]);
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.removeSubstring("(())", 1));   // (empty)
        System.out.println(s.removeSubstring("((()))", 2)); // ()
        System.out.println(s.removeSubstring(")()(", 1));   // )(
    }
}
