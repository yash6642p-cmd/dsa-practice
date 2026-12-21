// Day 62 Problem 5: Parsing A Boolean Expression (LC 1106) - Hard (stretch)
// Problem (Hinglish): 't'/'f' aur '!(x)', '&(x,y)', '|(x,y)' nested
// expression ko evaluate karo.
// Approach (Hinglish): Ek stack — 't','f',operators push, '(' ',' skip.
// ')' par values pop karke t/f count karo, operator pop karke result
// nikalo ('!': flip, '&': koi f na ho, '|': koi t ho), result push karo.
// Time: O(n), Space: O(n)
// Key learning: Nested expression = stack; ')' = group evaluate karo.
import java.util.*;

class Solution {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : expression.toCharArray()) {
            if (c == 't' || c == 'f' || c == '!' || c == '&' || c == '|') {
                stack.push(c);
            } else if (c == ')') {
                int tCount = 0, fCount = 0;
                while (stack.peek() == 't' || stack.peek() == 'f') {
                    if (stack.pop() == 't') tCount++;
                    else fCount++;
                }
                char op = stack.pop();
                boolean result;
                if (op == '!') result = fCount > 0;
                else if (op == '&') result = fCount == 0;
                else result = tCount > 0; // '|'
                stack.push(result ? 't' : 'f');
            }
            // '(' aur ',' skip
        }
        return stack.peek() == 't';
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.parseBoolExpr("&(|(f))"));    // false
        System.out.println(s.parseBoolExpr("|(f,f,f,t)")); // true
        System.out.println(s.parseBoolExpr("!(&(f,t))"));  // true
        System.out.println(s.parseBoolExpr("t"));           // true
    }
}
