// LC 2434 Using a Robot to Print the Lexicographically Smallest String - Medium
// Problem (Hinglish): s se stack t me daalo ya t se paper pe likho - sabse chhoti string banao.
// Approach: Remaining count se aage ka sabse chhota character jaano; stack top usse
// chhota/barabar ho to abhi pop karke likh do, warna wait karo.
// Time: O(n), Space: O(n)
// Key learning: Stack + remaining minimum = kab pop karna hai, yahi greedy hai.
import java.util.*;

class Solution {
    public String robotWithString(String s) {
        int[] remaining = new int[26];
        for (char ch : s.toCharArray()) remaining[ch - 'a']++;
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        int smallest = 0; // aage bacha sabse chhota character
        for (char ch : s.toCharArray()) {
            stack.push(ch);
            remaining[ch - 'a']--;
            while (smallest < 26 && remaining[smallest] == 0) smallest++;
            while (!stack.isEmpty() && (smallest == 26 || stack.peek() - 'a' <= smallest)) {
                ans.append(stack.pop()); // top aage ke sabse chhote se bada nahi
            }
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.robotWithString("zza"));  // azz
        System.out.println(sol.robotWithString("bac"));  // abc
        System.out.println(sol.robotWithString("bdda")); // addb
    }
}
