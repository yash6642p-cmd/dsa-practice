// LC 1111 Maximum Nesting Depth of Two Valid Parentheses Strings - Medium
// Problem (Hinglish): Valid parentheses string ko do valid hisso me baanto, max depth kam se kam rakho.
// Approach: Depth ki parity se group chuno - even depth A (0), odd depth B (1).
// Time: O(n), Space: O(1) extra
// Key learning: Matching bracket hamesha same group me jata hai parity trick se.
import java.util.*;

class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int[] ans = new int[seq.length()];
        int depth = 0;
        for (int i = 0; i < seq.length(); i++) {
            if (seq.charAt(i) == '(') {
                ans[i] = depth % 2; // khulne wala: current depth ki parity
                depth++;
            } else {
                depth--;            // band wala opening ke depth pe wapas
                ans[i] = depth % 2;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.maxDepthAfterSplit("(()())")));   // [0, 1, 1, 1, 1, 0]
        System.out.println(Arrays.toString(sol.maxDepthAfterSplit("()(())()"))); // [0, 0, 0, 1, 1, 0, 0, 0]
        System.out.println(Arrays.toString(sol.maxDepthAfterSplit("()")));       // [0, 0]
    }
}
