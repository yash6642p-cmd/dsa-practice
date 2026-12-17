// Day 58 Problem 2: Beautiful Towers I (LC 2865) - Medium
// Problem (Hinglish): Ek peak se dono taraf heights non-increasing, har height <= maxHeights[i]. Max sum batao.
// Approach (Hinglish): Har index ko peak maan ke dono taraf greedy min lete hue expand karo.
// Time: O(n^2), Space: O(1)
// Key learning: Peak fix kar do to baaki heights greedy se best banti hain.
class Solution {
    public long maximumSumOfHeights(java.util.List<Integer> maxHeights) {
        int n=maxHeights.size(); long ans=0;
        for(int peak=0;peak<n;peak++){
            long total=maxHeights.get(peak); int cur=maxHeights.get(peak);
            for(int j=peak-1;j>=0;j--){ cur=Math.min(cur,maxHeights.get(j)); total+=cur; }
            cur=maxHeights.get(peak);
            for(int j=peak+1;j<n;j++){ cur=Math.min(cur,maxHeights.get(j)); total+=cur; }
            ans=Math.max(ans,total);
        }
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.maximumSumOfHeights(java.util.Arrays.asList(5,3,4,1,1))); // 13
        System.out.println(s.maximumSumOfHeights(java.util.Arrays.asList(6,5,3,9,2,7))); // 22
    }
}
