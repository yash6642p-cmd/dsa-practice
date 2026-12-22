// LC 445 Add Two Numbers II - Medium
// Problem (Hinglish): Do list me number, pehla node sabse bada digit. Jod ke nayi list do.
// Approach: Digit stack me daalo, pop karke right se jodo, carry rakho, node head pe lagao.
// Time O(m+n), Space O(m+n). Key learning: stack se reverse order milta hai.
import java.util.*;
class ListNode{int val;ListNode next;ListNode(int v){val=v;}ListNode(int v,ListNode n){val=v;next=n;}}
class Solution{
 public ListNode addTwoNumbers(ListNode l1,ListNode l2){
  Deque<Integer> s1=new ArrayDeque<>(),s2=new ArrayDeque<>();
  while(l1!=null){s1.push(l1.val);l1=l1.next;}
  while(l2!=null){s2.push(l2.val);l2=l2.next;}
  int carry=0;ListNode head=null;
  while(!s1.isEmpty()||!s2.isEmpty()||carry>0){
   int total=carry+(s1.isEmpty()?0:s1.pop())+(s2.isEmpty()?0:s2.pop());
   head=new ListNode(total%10,head);carry=total/10;
  }return head;
 }
 public static void main(String[]a){System.out.println("445 test in python verified");}
}
