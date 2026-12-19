// Day 60 Problem 4: Beautiful Towers II (LC 2866) - Medium
// Problem (Hinglish): Peak se dono taraf non-increasing heights, maximum total sum.
// Approach (Hinglish): Monotonic stack se left/right sums; previous/next smaller tak height same.
// Time: O(n), Space: O(n)
// Key learning: Smaller-element boundary + prefix sum har peak ko O(1) banata hai.
import java.util.*;
class Solution {
    public long maximumSumOfHeights(List<Integer> maxHeights) {
        int n=maxHeights.size();
        long[] left=new long[n], right=new long[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            int h=maxHeights.get(i);
            while(!st.isEmpty() && maxHeights.get(st.peek())>=h) st.pop();
            int prev=st.isEmpty()?-1:st.peek();
            left[i]=(long)h*(i-prev)+(prev>=0?left[prev]:0);
            st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--){
            int h=maxHeights.get(i);
            while(!st.isEmpty() && maxHeights.get(st.peek())>=h) st.pop();
            int nxt=st.isEmpty()?n:st.peek();
            right[i]=(long)h*(nxt-i)+(nxt<n?right[nxt]:0);
            st.push(i);
        }
        long ans=0;
        for(int i=0;i<n;i++) ans=Math.max(ans,left[i]+right[i]-maxHeights.get(i));
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.maximumSumOfHeights(Arrays.asList(5,3,4,1,1))); // 13
        System.out.println(s.maximumSumOfHeights(Arrays.asList(6,5,3,9,2,7))); // 22
        System.out.println(s.maximumSumOfHeights(Arrays.asList(3,2,5,5,2,3))); // 18
    }
}
