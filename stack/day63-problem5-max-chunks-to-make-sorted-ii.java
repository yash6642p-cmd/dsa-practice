// LC 768 Max Chunks To Make Sorted II - Hard (stretch)
// Approach: Monotonic stack chunk-max ka, chhota number aaye to merge. Time O(n), Space O(n).
import java.util.*;
class Solution{
 public int maxChunksToSorted(int[] arr){
  Deque<Integer> st=new ArrayDeque<>();
  for(int x:arr){int cur=x;
   while(!st.isEmpty()&&st.peek()>x) cur=Math.max(cur,st.pop());
   st.push(cur);
  }return st.size();
 }
}
