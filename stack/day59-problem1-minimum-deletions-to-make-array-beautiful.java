// Day 59 Problem 1: Minimum Deletions to Make Array Beautiful (LC 2216) - Medium
// Problem (Hinglish): Minimum deletions taaki length even ho aur har pair (even index, next) me values alag hon.
// Approach (Hinglish): Kept elements stack me; size odd ho to top pair ka pehla hai, barabar wala naya element delete karo.
// Time: O(n), Space: O(n)
// Key learning: Stack size ki parity hi pair position bata deti hai.
import java.util.*;
class Solution {
    public int minDeletion(int[] nums) {
        Deque<Integer> st=new ArrayDeque<>();
        int deletions=0;
        for(int x: nums){
            if(st.size()%2==1 && st.peek()==x) deletions++;
            else st.push(x);
        }
        if(st.size()%2==1) deletions++;
        return deletions;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.minDeletion(new int[]{1,1,2,3,5})); // 1
        System.out.println(s.minDeletion(new int[]{1,1,2,2,3,3})); // 2
        System.out.println(s.minDeletion(new int[]{1,2})); // 0
    }
}
