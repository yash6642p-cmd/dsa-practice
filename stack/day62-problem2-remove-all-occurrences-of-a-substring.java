// Day 62 Problem 2: Remove All Occurrences of a Substring (LC 1910) - Medium
// Problem (Hinglish): s me se 'part' ko baar-baar hatao (leftmost),
// hatane se naya 'part' bane to use bhi hatao. Final string do.
// Approach (Hinglish): StringBuilder ko stack ki tarah use karo —
// char append karo, suffix 'part' ke barabar ho to use delete kar do.
// Time: O(n * m) worst, Space: O(n)
// Key learning: Stack = ab tak ka saaf result, sirf suffix check karo.

class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder stack = new StringBuilder();
        int m = part.length();
        for (char c : s.toCharArray()) {
            stack.append(c);
            int n = stack.length();
            if (n >= m && stack.substring(n - m).equals(part)) {
                stack.delete(n - m, n); // suffix 'part' hata diya
            }
        }
        return stack.toString();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.removeOccurrences("daabcbaabcbc", "abc")); // dab
        System.out.println(s.removeOccurrences("axxxxyyyyb", "xy"));     // ab
        System.out.println(s.removeOccurrences("abc", "d"));             // abc
    }
}
