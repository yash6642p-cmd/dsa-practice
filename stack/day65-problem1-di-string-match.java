// Day 65 Problem 1: LC 942 DI String Match (Easy) — Stack
// Problem (Hinglish): 'I' matlab agla number bada, 'D' matlab agla number chhota. 0..n ka ek permutation banao jo pattern follow kare.
// Approach (Hinglish): Numbers ko stack me daalte jao. 'I' aate hi stack khaali karke ulta order me nikaalo — D wali decreasing run apne aap ban jaati hai.
// Time: O(n) | Space: O(n)
// Key learning: Decreasing run ko stack se reverse karna classic trick hai.
import java.util.*;

class Solution {
    public int[] diStringMatch(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] ans = new int[s.length() + 1];
        int idx = 0;
        for (int i = 0; i <= s.length(); i++) {
            stack.push(i);
            if (i == s.length() || s.charAt(i) == 'I') {
                while (!stack.isEmpty()) ans[idx++] = stack.pop();
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.diStringMatch("IDID"))); // valid permutation
        System.out.println(Arrays.toString(sol.diStringMatch("DDI"))); // valid permutation
    }
}
