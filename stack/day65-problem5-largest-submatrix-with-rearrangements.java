// Day 65 Problem 5: LC 1727 Largest Submatrix With Rearrangements (Medium) — Stack
// Problem (Hinglish): Columns ko kisi bhi order me rearrange kar sakte ho. Sirf 1s wali sabse badi submatrix ka area batao.
// Approach (Hinglish): Har row ko histogram ki base samjho — har column ki consecutive 1s ki height rakho. Heights ko descending sort karo, width w pe area = height[w-1] * w.
// Time: O(m * n log n) | Space: O(n)
// Key learning: Column rearrange free hai to sorted heights hi best rectangle deti hai.
import java.util.*;

class Solution {
    public int largestSubmatrix(int[][] matrix) {
        int n = matrix[0].length;
        int[] heights = new int[n];
        int best = 0;
        for (int[] row : matrix) {
            for (int j = 0; j < n; j++) heights[j] = (row[j] == 1) ? heights[j] + 1 : 0;
            int[] sorted = heights.clone();
            Arrays.sort(sorted); // ascending; peeche se descending milega
            for (int w = 1; w <= n; w++) best = Math.max(best, sorted[n - w] * w);
        }
        return best;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.largestSubmatrix(new int[][]{{0,0,1},{1,1,1},{1,0,1}})); // 4
        System.out.println(s.largestSubmatrix(new int[][]{{1,0,1,0,1}})); // 3
    }
}
