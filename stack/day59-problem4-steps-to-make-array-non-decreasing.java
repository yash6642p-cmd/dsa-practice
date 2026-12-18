// Day 59 Problem 4: Steps to Make Array Non-decreasing (LC 2289) - Medium
// Problem (Hinglish): Har step me left-bade wale elements delete hote hain, total steps batao.
// Approach (Hinglish): Decreasing stack me (value, step); x se chhote pop karo, max step + 1 = x ka step agar bada bacha ho.
// Time: O(n), Space: O(n)
// Key learning: Element ka death time peeche walon ke death time se banta hai.
import java.util.*;
class Solution {
    public int totalSteps(int[] nums) {
        Deque<int[]> st=new ArrayDeque<>(); // {value, step}
        int ans=0;
        for(int x: nums){
            int cur=0;
            while(!st.isEmpty() && st.peek()[0]<=x)
                cur=Math.max(cur,st.pop()[1]);
            cur = st.isEmpty() ? 0 : cur+1;
            ans=Math.max(ans,cur);
            st.push(new int[]{x,cur});
        }
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.totalSteps(new int[]{5,3,4,4,7,3,6,11,8,5,11})); // 3
        System.out.println(s.totalSteps(new int[]{4,5,7,7,13})); // 0
        System.out.println(s.totalSteps(new int[]{10,1,2,3,4,5,6,1,2,3})); // 6
    }
}
