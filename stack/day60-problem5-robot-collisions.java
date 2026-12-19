// Day 60 Problem 5: Robot Collisions (LC 2751) - Hard
// Problem (Hinglish): Takkar me kam health wala marta hai, jeetne wale ki health 1 kam; survivors original order me.
// Approach (Hinglish): Position sort karo, right walon ko stack me rakho, left wala top se ladta hai.
// Time: O(n log n), Space: O(n)
// Key learning: Sort + stack collision simulation ka classic pattern hai.
import java.util.*;
class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n=positions.length;
        Integer[] order=new Integer[n];
        for(int i=0;i<n;i++) order[i]=i;
        Arrays.sort(order,(a,b)->Integer.compare(positions[a],positions[b]));
        int[] health=healths.clone();
        Deque<Integer> st=new ArrayDeque<>();
        for(int i: order){
            if(directions.charAt(i)=='R') st.push(i);
            else {
                while(!st.isEmpty() && health[i]>0){
                    int j=st.peek();
                    if(health[j]<health[i]){ health[i]--; health[j]=0; st.pop(); }
                    else if(health[j]>health[i]){ health[j]--; health[i]=0; }
                    else { health[j]=0; health[i]=0; st.pop(); }
                }
            }
        }
        List<Integer> ans=new ArrayList<>();
        for(int h: health) if(h>0) ans.add(h);
        return ans;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        System.out.println(s.survivedRobotsHealths(new int[]{5,4,3,2,1},new int[]{2,17,9,15,10},"RRRRR")); // [2, 17, 9, 15, 10]
        System.out.println(s.survivedRobotsHealths(new int[]{3,5,2,6},new int[]{10,10,15,12},"RLRL")); // [14]
        System.out.println(s.survivedRobotsHealths(new int[]{1,2,5,6},new int[]{10,10,11,11},"RLRL")); // []
    }
}
