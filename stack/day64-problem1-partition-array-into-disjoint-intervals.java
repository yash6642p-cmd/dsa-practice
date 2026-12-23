// Day 64 Problem 1: LC 915 Partition Array into Disjoint Intervals (Medium) — Stack
// Problem (Hinglish): Array ko left/right me aise kaato ki left ka har element <= right ka har element ho, left sabse chhota ho. Left ki length return karo.
// Approach (Hinglish): Suffix min pehle banao (right side ka sabse chhota), phir left se prefix max chalao. Jaha prefixMax <= suffixMin[next], wahi pehla valid cut hai — monotonic boundary wala soch.
// Time: O(n) | Space: O(n)
// Key learning: Prefix max + suffix min = partition cut ek scan me.

class Solution {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n + 1];
        suffixMin[n] = Integer.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) suffixMin[i] = Math.min(nums[i], suffixMin[i + 1]);
        int leftMax = nums[0];
        for (int i = 0; i < n - 1; i++) {
            leftMax = Math.max(leftMax, nums[i]);
            if (leftMax <= suffixMin[i + 1]) return i + 1;
        }
        return n - 1;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.partitionDisjoint(new int[]{5,0,3,8,6})); // 3
        System.out.println(s.partitionDisjoint(new int[]{1,1,1,0,6,12})); // 4
    }
}
