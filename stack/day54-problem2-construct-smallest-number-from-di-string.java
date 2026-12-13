// LC 2375 Construct Smallest Number From DI String - Medium
// Problem (Hinglish): I = agla digit bada, D = agla digit chhota.
// Digits 1-9 bina repeat, sabse chhoti valid number-string banao.
// Approach: 1..n+1 stack me push karo. I aaye ya end ho to stack pop
// karke answer me daalo - D wala run reverse ho jata hai.
// Time: O(n), Space: O(n)
// Key learning: Lagatar D = decreasing run, stack use reverse kar deta hai.
import java.util.*;

class Solution {
    public String smallestNumber(String pattern) {
        StringBuilder ans = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= pattern.length(); i++) {
            stack.push(i + 1);
            if (i == pattern.length() || pattern.charAt(i) == 'I') {
                while (!stack.isEmpty()) ans.append(stack.pop());
            }
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.smallestNumber("IIIDIDDD")); // 123549876
        System.out.println(sol.smallestNumber("DDD"));      // 4321
        System.out.println(sol.smallestNumber("I"));        // 12
        System.out.println(sol.smallestNumber("D"));        // 21
    }
}
