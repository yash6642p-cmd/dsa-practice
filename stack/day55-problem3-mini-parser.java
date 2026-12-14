// LC 385 Mini Parser - Medium
// Problem (Hinglish): String jaise "[123,[456,[789]]]" ko nested list
// structure (NestedInteger) me badlo. Bina bracket wali string = single number.
// Approach: Stack of lists. '[' aaya to nayi list push, number ke digits
// jama karo, ',' ya ']' pe number finalize karke top list me add karo.
// ']' pe list pop karke uske parent (naya top) me add kar do.
// Time: O(n), Space: O(n)
// Key learning: Nested structure parse karna = stack; '[' push, ']' pop-and-merge.
// NOTE: LeetCode pe sirf Solution class paste karna; NestedInteger wahan pehle se hai
// (interface + ready implementation). Neeche wali local class sirf test ke liye hai.
import java.util.*;

class NestedInteger {
    private Integer value;
    private List<NestedInteger> list;
    public NestedInteger() { this.list = new ArrayList<>(); }
    public NestedInteger(int value) { this.value = value; }
    public boolean isInteger() { return value != null; }
    public Integer getInteger() { return value; }
    public void add(NestedInteger ni) { list.add(ni); }
    public List<NestedInteger> getList() { return list; }
}

class Solution {
    public NestedInteger deserialize(String s) {
        if (s.charAt(0) != '[')                       // single number wala case
            return new NestedInteger(Integer.parseInt(s));
        Deque<NestedInteger> stack = new ArrayDeque<>();
        StringBuilder num = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '[') {
                stack.push(new NestedInteger());      // nayi list shuru
            } else if (ch == ',' || ch == ']') {
                if (num.length() > 0) {               // pending number add karo
                    stack.peek().add(new NestedInteger(Integer.parseInt(num.toString())));
                    num.setLength(0);
                }
                if (ch == ']') {
                    NestedInteger done = stack.pop(); // list band hui
                    if (!stack.isEmpty()) stack.peek().add(done); // parent me daal do
                    else return done;                 // sabse bahar wali list
                }
            } else {
                num.append(ch);                       // digit ya '-' jama karo
            }
        }
        return stack.peek();
    }

    static String show(NestedInteger ni) {
        if (ni.isInteger()) return String.valueOf(ni.getInteger());
        StringBuilder sb = new StringBuilder("[");
        List<NestedInteger> l = ni.getList();
        for (int i = 0; i < l.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(show(l.get(i)));
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(show(sol.deserialize("324")));               // 324
        System.out.println(show(sol.deserialize("[123,[456,[789]]]"))); // [123,[456,[789]]]
        System.out.println(show(sol.deserialize("[]")));                // []
        System.out.println(show(sol.deserialize("[-1,[2,[]],3]")));     // [-1,[2,[]],3]
    }
}
