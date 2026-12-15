// LC 726 Number of Atoms - Hard
// Problem (Hinglish): Chemical formula (jaise "K4(ON(SO3)2)2") me har atom ki total
// count nikalo, naam alphabetical order me, count 1 ho to number mat likho.
// Approach: Stack of maps - '(' pe naya map push, ')' pe pop karke peeche wale
// number se multiply karke neeche wale map me merge. Atom top map me add hota hai.
// Time: O(n log n) (final sort), Space: O(n)
// Key learning: Nested brackets = stack of counters; multiplier poore group pe lagta hai.
import java.util.*;

class Solution {
    public String countOfAtoms(String formula) {
        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new HashMap<>()); // sabse bahar wala level
        int i = 0, n = formula.length();
        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(new HashMap<>()); // naya group shuru
                i++;
            } else if (c == ')') {
                Map<String, Integer> top = stack.pop();
                i++;
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int mult = (i > start) ? Integer.parseInt(formula.substring(start, i)) : 1;
                for (Map.Entry<String, Integer> e : top.entrySet()) {
                    stack.peek().merge(e.getKey(), e.getValue() * mult, Integer::sum);
                }
            } else { // atom ka naam: ek bada akshar + chhote akshar
                int start = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) i++;
                String name = formula.substring(start, i);
                start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int cnt = (i > start) ? Integer.parseInt(formula.substring(start, i)) : 1;
                stack.peek().merge(name, cnt, Integer::sum);
            }
        }
        Map<String, Integer> counts = new TreeMap<>(stack.peek()); // alphabetical
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            sb.append(e.getKey());
            if (e.getValue() > 1) sb.append(e.getValue());
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countOfAtoms("H2O"));            // H2O
        System.out.println(sol.countOfAtoms("Mg(OH)2"));        // H2MgO2
        System.out.println(sol.countOfAtoms("K4(ON(SO3)2)2"));   // K4N2O14S4
    }
}
