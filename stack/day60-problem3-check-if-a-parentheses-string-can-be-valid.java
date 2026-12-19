// Day 60 Problem 3: Check if a Parentheses String Can Be Valid (LC 2116) - Medium
// Problem (Hinglish): Unlocked brackets badal ke kya valid parentheses string ban sakti hai?
// Approach (Hinglish): Balance ki range [lo,hi] rakho; hi negative = impossible, end me lo==0.
// Time: O(n), Space: O(1)
// Key learning: Range track karo, ek fixed balance nahi.
import java.util.*;
class Solution {
    public boolean canBeValid(String s, String locked) {
        if(s.length()%2==1) return false;
        int lo=0, hi=0;
        for(int i=0;i<s.length();i++){
            if(locked.charAt(i)=='1'){
                if(s.charAt(i)=='('){ lo++; hi++; } else { lo--; hi--; }
            } else { lo--; hi++; }
            if(hi<0) return false;
            lo=Math.max(lo,0);
        }
        return lo==0;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.canBeValid("))()))","010100")); // true
        System.out.println(s.canBeValid("()()","0000")); // true
        System.out.println(s.canBeValid(")","0")); // false
    }
}
