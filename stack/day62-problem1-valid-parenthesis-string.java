// Day 62 Problem 1: Valid Parenthesis String (LC 678) - Medium
// Problem (Hinglish): String me '(', ')' aur '*' hain. '*' ko '(',
// ')' ya khaali maan sakte hain. Kya string valid ban sakti hai?
// Approach (Hinglish): Do stack — '(' ke index aur '*' ke index.
// ')' par pehle '(' pop, na ho to '*' ko '(' maan ke pop, dono na
// hon to false. End me bache '(' ko unke baad wale '*' se match karo.
// Time: O(n), Space: O(n)
// Key learning: Wildcard ka decision position dekh ke baad me lo.
import java.util.*;

class Solution {
    public boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>(); // '(' ke index
        Deque<Integer> star = new ArrayDeque<>(); // '*' ke index
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') open.push(i);
            else if (c == '*') star.push(i);
            else { // ')'
                if (!open.isEmpty()) open.pop();
                else if (!star.isEmpty()) star.pop(); // '*' = '('
                else return false;
            }
        }
        while (!open.isEmpty() && !star.isEmpty()) {
            if (open.peek() > star.peek()) return false; // star pehle hai
            open.pop();
            star.pop();
        }
        return open.isEmpty();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.checkValidString("()"));     // true
        System.out.println(s.checkValidString("(*))"));   // true
        System.out.println(s.checkValidString("(((***")); // true
        System.out.println(s.checkValidString(")("));     // false
        System.out.println(s.checkValidString("(((*"));   // false
    }
}
