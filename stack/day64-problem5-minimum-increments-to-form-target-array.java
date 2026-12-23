// Day 64 Problem 5: LC 1526 Minimum Number of Increments on Subarrays to Form a Target Array (Hard) — Stack
// Problem (Hinglish): Zero array se target banana hai, ek operation me koi subarray ke sab element +1. Minimum operations batao.
// Approach (Hinglish): Bars ki tarah socho (monotonic stack wali height soch). Pehla element target[0] operations mangta hai. Jaha height pichle se badhe, utne naye operations wahi se shuru honge; jaha ghate/same, purane operations hi kaafi hai. Answer = target[0] + saare positive badhaav ka sum.
// Time: O(n) | Space: O(1)
// Key learning: Hard dikhne wala problem, par sirf upward steps ginne hai — difference array ka kamaal.

class Solution {
    public int minNumberOperations(int[] target) {
        int ans = target[0];
        for (int i = 1; i < target.length; i++) {
            if (target[i] > target[i - 1]) ans += target[i] - target[i - 1];
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minNumberOperations(new int[]{1,2,3,2,1})); // 3
        System.out.println(s.minNumberOperations(new int[]{3,1,5,4,2})); // 7
    }
}
