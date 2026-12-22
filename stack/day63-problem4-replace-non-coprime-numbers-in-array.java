// LC 2197 Replace Non-Coprime Numbers in Array - Hard
// Approach: Stack, top se gcd>1 to LCM merge, chain check. Time O(n log A), Space O(n).
import java.util.*;
class Solution{
 long gcd(long a,long b){return b==0?a:gcd(b,a%b);}
 public List<Integer> replaceNonCoprimes(int[] nums){
  Deque<Long> st=new ArrayDeque<>();
  for(int x:nums){long cur=x;
   while(!st.isEmpty()&&gcd(st.peek(),cur)>1){long top=st.pop();cur=top/gcd(top,cur)*cur;}
   st.push(cur);
  }
  List<Integer> ans=new ArrayList<>();
  while(!st.isEmpty()) ans.add((int)(long)st.removeLast());
  return ans;
 }
}
