// Day 64 Problem 4: LC 3412 Find Mirror Score of a String (Medium) — Stack
// Problem (Hinglish): a ka mirror z, b ka y, aise hi. Left se right chalo, har index pe sabse paas wala unmarked mirror index mile to dono mark karo aur distance score me jodo.
// Approach (Hinglish): Har letter ke liye ek stack rakho unmarked indices ka. Current letter ka mirror stack khali nahi hai to top pop karo — wahi sabse paas wala hai (LIFO). Warna current index apne stack me push karo.
// Time: O(n) | Space: O(n)
// Key learning: 'Sabse paas wala pichla' sunte hi stack — top hi closest hota hai.

class Solution {
    public long calculateScore(String s) {
        java.util.ArrayDeque<Integer>[] stacks = new java.util.ArrayDeque[26];
        for (int i = 0; i < 26; i++) stacks[i] = new java.util.ArrayDeque<>();
        long score = 0;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            int mirror = 25 - idx;
            if (!stacks[mirror].isEmpty()) score += i - stacks[mirror].pop();
            else stacks[idx].push(i);
        }
        return score;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.calculateScore("aczzx")); // 5
        System.out.println(s.calculateScore("abcdef")); // 0
    }
}
