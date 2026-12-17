// Day 58 Problem 1: Shortest Unsorted Continuous Subarray (LC 581) - Medium
// Problem (Hinglish): Sabse chhota continuous subarray batao jise sort karne se pura array sorted ho jaye.
// Approach (Hinglish): Increasing stack se left boundary, reverse decreasing stack se right boundary.
// Time: O(n), Space: O(n)
// Key learning: Monotonic stack out-of-place range ki boundary ek pass me deta hai.
import java.util.*;
class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length, left=n, right=-1;
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) left=Math.min(left,st.pop());
            st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<nums[i]) right=Math.max(right,st.pop());
            st.push(i);
        }
        return right<left?0:right-left+1;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.findUnsortedSubarray(new int[]{2,6,4,8,10,9,15})); // 5
        System.out.println(s.findUnsortedSubarray(new int[]{1,2,3,4})); // 0
        System.out.println(s.findUnsortedSubarray(new int[]{1})); // 0
    }
}
