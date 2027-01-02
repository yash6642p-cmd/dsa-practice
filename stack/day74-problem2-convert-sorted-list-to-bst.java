// LC 109 Convert Sorted List to Binary Search Tree - Medium
// Problem (Hinglish): Sorted linked list ko height-balanced BST me badlo.
// Approach: Values array me nikalo, beech wala element root banao, left/right half se subtree banao.
// Time O(n), Space O(n). Key learning: Sorted data ka mid = balanced BST ka root.
// LeetCode pe sirf Solution class paste karni hai, ListNode/TreeNode waha already hote hain.
import java.util.*;
class ListNode{int val;ListNode next;ListNode(int v){val=v;}}
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
 private List<Integer> vals=new ArrayList<>();
 public TreeNode sortedListToBST(ListNode head){
  while(head!=null){ vals.add(head.val); head=head.next; } // mid turant mile isliye array
  return build(0,vals.size()-1);
 }
 private TreeNode build(int l,int r){
  if(l>r) return null;
  int mid=(l+r)/2; // beech wala root, dono side barabar
  TreeNode node=new TreeNode(vals.get(mid));
  node.left=build(l,mid-1);
  node.right=build(mid+1,r);
  return node;
 }
}
