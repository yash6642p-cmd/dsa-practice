// LC 880 Decoded String at Index - Medium
// Problem (Hinglish): Letters likho, digit aaye to ab tak ki string utni
// baar repeat. Decoded string ka k-th character bina huge string banaye.
// Approach: Total length nikalo, phir peeche se chalo - k modulo size,
// digit pe size divide, letter pe k == 0 ho to wahi answer.
// Time: O(n), Space: O(1)
// Key learning: Huge repeat ko aage nahi, peeche se undo karo.
class Solution {
    public String decodeAtIndex(String s, int k) {
        long size = 0;
        for (char ch : s.toCharArray()) {
            size = Character.isDigit(ch) ? size * (ch - '0') : size + 1;
        }
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            k %= size;
            if (k == 0 && Character.isLetter(ch)) return String.valueOf(ch);
            if (Character.isDigit(ch)) size /= (ch - '0');
            else size--;
        }
        return "";
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.decodeAtIndex("leet2code3", 10)); // o
        System.out.println(sol.decodeAtIndex("ha22", 5));       // h
        System.out.println(sol.decodeAtIndex("a2345678999999999999999", 1)); // a
        System.out.println(sol.decodeAtIndex("abc", 2));        // b
    }
}
