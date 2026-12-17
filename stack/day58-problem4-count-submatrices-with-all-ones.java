// Day 58 Problem 4: Count Submatrices With All Ones (LC 1504) - Medium
// Problem (Hinglish): Binary matrix me all-ones submatrices ka count batao.
// Approach (Hinglish): Har row histogram base; monotonic stack DP se is row pe khatam hone wali count.
// Time: O(m*n), Space: O(n)
// Key learning: 2D counting = row-wise histogram + stack DP.
import java.util.*;
class Solution {
    public int numSubmat(int[][] mat) {
        int n=mat[0].length; int[] heights=new int[n]; int ans=0;
        for(int[] row: mat){
            for(int j=0;j<n;j++) heights[j]=(row[j]==1?heights[j]+1:0);
            Deque<Integer> st=new ArrayDeque<>(); int[] dp=new int[n];
            for(int j=0;j<n;j++){
                while(!st.isEmpty() && heights[st.peek()]>=heights[j]) st.pop();
                int prev=st.isEmpty()?-1:st.peek();
                dp[j]=heights[j]*(j-prev)+(prev==-1?0:dp[prev]);
                ans+=dp[j]; st.push(j);
            }
        }
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.numSubmat(new int[][]{{1,0,1},{1,1,0},{1,1,0}})); // 13
        System.out.println(s.numSubmat(new int[][]{{0,1,1,0},{0,1,1,1},{1,1,1,0}})); // 24
    }
}
