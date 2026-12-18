// Day 59 Problem 3: Minimum Cost Tree From Leaf Values (LC 1130) - Medium
// Problem (Hinglish): Internal node = dono subtree ke max leaf ka product, total minimum karo.
// Approach (Hinglish): Decreasing monotonic stack; pop hone wala chhota element apne chhote bade neighbour se merge hota hai.
// Time: O(n), Space: O(n)
// Key learning: Har chhote element ka sabse sasta partner uska smaller greater neighbour hai.
import java.util.*;
class Solution {
    public int mctFromLeafValues(int[] arr) {
        Deque<Integer> st=new ArrayDeque<>();
        st.push(Integer.MAX_VALUE);
        int ans=0;
        for(int x: arr){
            while(st.peek()<=x){
                int mid=st.pop();
                ans+=mid*Math.min(st.peek(),x);
            }
            st.push(x);
        }
        while(st.size()>2) ans+=st.pop()*st.peek();
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.mctFromLeafValues(new int[]{6,2,4})); // 32
        System.out.println(s.mctFromLeafValues(new int[]{4,11})); // 44
        System.out.println(s.mctFromLeafValues(new int[]{2,3})); // 6
    }
}
