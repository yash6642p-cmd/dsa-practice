// Day 64 Problem 3: LC 2012 Sum of Beauty in the Array (Medium) — Stack
// Problem (Hinglish): Beech wale har index ki beauty: 2 agar left ke sabse bada aur right ke sabse chhota ho, 1 agar sirf neighbours ke beech ho, warna 0. Sum return karo.
// Approach (Hinglish): Suffix min banao, left max chalate hue jao. leftMax < nums[i] < suffixMin[i+1] to 2, warna neighbour check se 1/0. Wahi prefix/suffix monotonic soch jo LC 915 me thi, yaha har index pe.
// Time: O(n) | Space: O(n)
// Key learning: Global condition ke liye prefix/suffix, local ke liye neighbour — order matter karta hai.

class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(nums[i], suffixMin[i + 1]);
        int leftMax = nums[0], ans = 0;
        for (int i = 1; i < n - 1; i++) {
            if (leftMax < nums[i] && nums[i] < suffixMin[i + 1]) ans += 2;
            else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) ans += 1;
            leftMax = Math.max(leftMax, nums[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.sumOfBeauties(new int[]{1,2,3})); // 2
        System.out.println(s.sumOfBeauties(new int[]{2,4,6,4})); // 1
    }
}
