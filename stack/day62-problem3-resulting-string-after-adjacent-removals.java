// Day 62 Problem 3: Resulting String After Adjacent Removals (LC 3561) - Medium
// Problem (Hinglish): Adjacent consecutive letters (a-b, ..., z-a
// circular bhi) ki leftmost pair baar-baar hatao. Final string do.
// Approach (Hinglish): StringBuilder stack — naya letter top se
// consecutive (diff 1 ya 25) ho to top delete, letter skip; warna append.
// Time: O(n), Space: O(n)
// Key learning: Adjacent-cancel pattern = stack, sirf top se compare.

class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = stack.length();
            if (n > 0) {
                int diff = Math.abs(stack.charAt(n - 1) - c);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(n - 1); // dono cancel
                    continue;
                }
            }
            stack.append(c);
        }
        return stack.toString();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.resultingString("adcb")); // (empty)
        System.out.println(s.resultingString("zadb")); // db
        System.out.println(s.resultingString("abc"));  // c
        System.out.println(s.resultingString("ac"));   // ac
    }
}
