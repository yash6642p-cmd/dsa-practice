// LC 2130 Maximum Twin Sum - Medium
// Problem: i aur n-1-i twin, max sum batao. Approach: value stack/list me, dono ends pair.
// Time O(n), Space O(n). Key learning: peeche se access = stack/list.
import java.util.*;
class ListNode{int val;ListNode next;ListNode(int v){val=v;}}
class Solution{
 public int pairSum(ListNode head){
  List<Integer> st=new ArrayList<>();
  while(head!=null){st.add(head.val);head=head.next;}
  int ans=0,n=st.size();
  for(int i=0;i<n/2;i++) ans=Math.max(ans,st.get(i)+st.get(n-1-i));
  return ans;
 }
}
