// Day 64 Problem 2: LC 1996 The Number of Weak Characters in the Game (Medium) — Stack
// Problem (Hinglish): Har character ke attack/defense diye hai. Weak wo hai jiske dono strictly kam ho kisi dusre se. Weak count karo.
// Approach (Hinglish): Attack descending, same attack pe defense ascending sort karo. Phir maxDefense yaad rakho — current defense usse chhota matlab pehle koi zyada attack + zyada defense wala mil chuka. Same-attack wale ek dusre ko weak nahi banate, isliye tie pe ascending.
// Time: O(n log n) | Space: O(1) extra (sort ke alawa)
// Key learning: Sort direction + tie-breaker hi 2D dominance ko 1D bana deta hai.

class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        java.util.Arrays.sort(properties, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        int maxDef = 0, ans = 0;
        for (int[] p : properties) {
            if (p[1] < maxDef) ans++;
            else maxDef = p[1];
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.numberOfWeakCharacters(new int[][]{{5,5},{6,3},{3,6}})); // 0
        System.out.println(s.numberOfWeakCharacters(new int[][]{{2,2},{3,3}})); // 1
    }
}
