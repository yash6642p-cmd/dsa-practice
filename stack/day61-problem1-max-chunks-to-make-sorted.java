// Day 61 Problem 1: Max Chunks To Make Sorted (LC 769) - Medium
// Problem (Hinglish): arr 0..n-1 ka permutation hai. Chunks me kaato,
// har chunk sort karo, jodo — final sorted hona chahiye. Max chunks?
// Approach (Hinglish): Left se running maximum track karo. Jab max == i,
// prefix exactly 0..i hai, wahan cut kar sakte hain, count++.
// Time: O(n), Space: O(1)
// Key learning: Permutation me prefix max == index matlab chunk boundary.

class Solution {
    public int maxChunksToSorted(int[] arr) {
        int chunks = 0;
        int curMax = -1;
        for (int i = 0; i < arr.length; i++) {
            curMax = Math.max(curMax, arr[i]); // ab tak ka sabse bada
            if (curMax == i) chunks++;         // prefix complete, cut karo
        }
        return chunks;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxChunksToSorted(new int[]{4,3,2,1,0})); // 1
        System.out.println(s.maxChunksToSorted(new int[]{1,0,2,3,4})); // 4
        System.out.println(s.maxChunksToSorted(new int[]{0,2,1,3}));   // 3
    }
}
