// Day 58 Problem 3: Maximum Subarray Min-Product (LC 1856) - Medium
// Problem (Hinglish): Subarray ka min-product = min * sum, maximum batao mod 1e9+7 me.
// Approach (Hinglish): Prefix sum + monotonic increasing stack; har element ko minimum maan ke uska range.
// Time: O(n), Space: O(n)
// Key learning: Har element ko minimum maan ke range nikalna classic monotonic pattern hai.
import java.util.*;
class Solution {
    public int maxSumMinProduct(int[] nums) {
        int n=nums.length; long[] pref=new long[n+1];
        for(int i=0;i<n;i++) pref[i+1]=pref[i]+nums[i];
        long ans=0; Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<=n;i++){
            int cur=(i==n?0:nums[i]);
            while(!st.isEmpty() && nums[st.peek()]>=cur){
                int idx=st.pop(); int left=st.isEmpty()?-1:st.peek();
                ans=Math.max(ans,(long)nums[idx]*(pref[i]-pref[left+1]));
            }
            st.push(i);
        }
        return (int)(ans%1000000007L);
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.maxSumMinProduct(new int[]{1,2,3,2})); // 14
        System.out.println(s.maxSumMinProduct(new int[]{3,1,5,6,4,2})); // 60
    }
}
