// Day 65 Problem 4: LC 795 Number of Subarrays with Bounded Maximum (Medium) — Stack
// Problem (Hinglish): Kitne subarrays hai jinka maximum [left, right] range me hai?
// Approach (Hinglish): Count(max <= right) - Count(max < left). Har bound ke liye streak chalao: valid element aaya to streak++, aur utne hi naye subarrays bante hai.
// Time: O(n) | Space: O(1)
// Key learning: Range count = do one-sided counts ka difference.

class Solution {
    private long countAtMost(int[] nums, int bound) {
        long ans = 0; int streak = 0;
        for (int x : nums) {
            streak = (x <= bound) ? streak + 1 : 0;
            ans += streak;
        }
        return ans;
    }
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return (int) (countAtMost(nums, right) - countAtMost(nums, left - 1));
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.numSubarrayBoundedMax(new int[]{2,1,4,3}, 2, 3)); // 3
        System.out.println(s.numSubarrayBoundedMax(new int[]{2,9,2,5,6}, 2, 8)); // 7
    }
}
