// Day 60 Problem 1: Minimum Deletions to Make String Balanced (LC 1653) - Medium
// Problem (Hinglish): Minimum deletions taaki saare 'a' pehle, saare 'b' baad me hon.
// Approach (Hinglish): b count rakho; 'a' ke pehle b ho to ek deletion, b count kam.
// Time: O(n), Space: O(1)
// Key learning: Har "ba" jodi pe ek deletion pakka hai.
import java.util.*;
class Solution {
    public int minimumDeletions(String s) {
        int b=0, deletions=0;
        for(char ch: s.toCharArray()){
            if(ch=='b') b++;
            else if(b>0){ deletions++; b--; }
        }
        return deletions;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.minimumDeletions("aababbab")); // 2
        System.out.println(s.minimumDeletions("bbaaaaabb")); // 2
        System.out.println(s.minimumDeletions("ba")); // 1
    }
}
