// Day 58 Problem 5: Maximum Score of a Good Subarray (LC 1793) - Hard
// Problem (Hinglish): Subarray index k ko include kare, score = min * length, maximum batao.
// Approach (Hinglish): Monotonic stack boundaries; range k ko cover kare to score candidate.
// Time: O(n), Space: O(n)
// Key learning: Histogram boundary trick + k-cover condition.
import java.util.*;
class Solution {
    public int maximumScore(int[] nums, int k) {
        int n=nums.length; int[] left=new int[n], right=new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            left[i]=st.isEmpty()?-1:st.peek(); st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
            right[i]=st.isEmpty()?n:st.peek(); st.push(i);
        }
        int ans=0;
        for(int i=0;i<n;i++) if(left[i]<k && k<right[i]) ans=Math.max(ans,nums[i]*(right[i]-left[i]-1));
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.maximumScore(new int[]{1,4,3,7,4,5},3)); // 15
        System.out.println(s.maximumScore(new int[]{5,5,4,5,4,1,1,1},0)); // 20
    }
}
