// LC 1717 Maximum Score From Removing Substrings - Medium
// Problem (Hinglish): String se "ab" hatane pe x points, "ba" hatane pe y
// points. Kitni bhi baar hata sakte ho - maximum total points nikalo.
// Approach: Greedy - pehle zyada points wala pair poora hatao, phir doosra.
// Ek pass me stack se pair hatana: top + current char pair bane to pop + score.
// Pehle mehenga pair isliye, kyunki sasta pair pehle hatane se mehenga toot sakta hai.
// Time: O(n), Space: O(n) stack
// Key learning: Do competing patterns me pehle high-value wala; adjacent
// pair removal hamesha stack se hota hai (naye neighbours khud jud jate hain).
import java.util.*;

class Solution {
    public int maximumGain(String s, int x, int y) {
        // zyada points wala pair pehle
        if (x >= y) {
            StringBuilder rest = new StringBuilder();
            int score = remove(s, 'a', 'b', x, rest);
            return score + remove(rest.toString(), 'b', 'a', y, new StringBuilder());
        } else {
            StringBuilder rest = new StringBuilder();
            int score = remove(s, 'b', 'a', y, rest);
            return score + remove(rest.toString(), 'a', 'b', x, new StringBuilder());
        }
    }

    private int remove(String s, char first, char second, int points, StringBuilder rest) {
        Deque<Character> stack = new ArrayDeque<>();
        int score = 0;
        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek() == first && ch == second) {
                stack.pop();             // pair mila, hata do
                score += points;
            } else {
                stack.push(ch);
            }
        }
        // stack ulta hai, seedha karke rest me daalo (doosre pass ke liye)
        List<Character> chars = new ArrayList<>(stack);
        for (int i = chars.size() - 1; i >= 0; i--) rest.append(chars.get(i));
        return score;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.maximumGain("cdbcbbaaabab", 4, 5));   // 19
        System.out.println(sol.maximumGain("aabbaaxybbaabb", 5, 4)); // 20
        System.out.println(sol.maximumGain("ab", 5, 4));             // 5
        System.out.println(sol.maximumGain("ba", 5, 4));             // 4
        System.out.println(sol.maximumGain("aaaa", 5, 4));           // 0
    }
}
