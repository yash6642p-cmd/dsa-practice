// Day 59 Problem 2: Longest Well-Performing Interval (LC 1124) - Medium
// Problem (Hinglish): Sabse lamba interval jisme >8 ghante wale din zyada hon.
// Approach (Hinglish): +1/-1 prefix sum, decreasing monotonic stack of minimum prefixes, phir right se scan.
// Time: O(n), Space: O(n)
// Key learning: Positive-sum subarray ke liye prefix + monotonic stack classic hai.
import java.util.*;
class Solution {
    public int longestWPI(int[] hours) {
        int n=hours.length;
        int[] pref=new int[n+1];
        for(int i=0;i<n;i++) pref[i+1]=pref[i]+(hours[i]>8?1:-1);
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<=n;i++)
            if(st.isEmpty() || pref[i]<pref[st.peek()]) st.push(i);
        int ans=0;
        for(int j=n;j>=0;j--)
            while(!st.isEmpty() && pref[j]>pref[st.peek()])
                ans=Math.max(ans,j-st.pop());
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.longestWPI(new int[]{9,9,6,0,6,6,9})); // 3
        System.out.println(s.longestWPI(new int[]{6,6,6})); // 0
        System.out.println(s.longestWPI(new int[]{9,6,9})); // 3
    }
}
