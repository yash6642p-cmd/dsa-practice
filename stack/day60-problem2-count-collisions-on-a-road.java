// Day 60 Problem 2: Count Collisions on a Road (LC 2211) - Medium
// Problem (Hinglish): L/R/S cars ke total collisions count karo.
// Approach (Hinglish): Shuru ke L aur end ke R trim karo; beech ki non-S cars hi takrayengi.
// Time: O(n), Space: O(1)
// Key learning: Trim ke baad simulation ki zaroorat nahi.
import java.util.*;
class Solution {
    public int countCollisions(String directions) {
        int i=0, j=directions.length()-1, ans=0;
        while(i<=j && directions.charAt(i)=='L') i++;
        while(j>=i && directions.charAt(j)=='R') j--;
        for(int k=i;k<=j;k++) if(directions.charAt(k)!='S') ans++;
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.countCollisions("RLRSLL")); // 5
        System.out.println(s.countCollisions("LLRR")); // 0
        System.out.println(s.countCollisions("RL")); // 2
    }
}
