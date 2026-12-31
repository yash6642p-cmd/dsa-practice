// LC 1382 Balance a Binary Search Tree - Medium
// Problem (Hinglish): BST ko balanced BST me badlo.
// Approach: Stack inorder sorted list, phir mid-root rebuild.
// Time O(n), Space O(n). Key learning: inorder + rebuild = rebalance.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
 List<Integer> vals=new ArrayList<>();
 public TreeNode balanceBST(TreeNode root){
  Deque<TreeNode> st=new ArrayDeque<>(); TreeNode cur=root;
  while(!st.isEmpty()||cur!=null){
   while(cur!=null){st.push(cur);cur=cur.left;}
   cur=st.pop(); vals.add(cur.val); cur=cur.right;
  } return build(0,vals.size()-1);
 }
 TreeNode build(int lo,int hi){
  if(lo>hi) return null;
  int m=(lo+hi)/2; TreeNode n=new TreeNode(vals.get(m));
  n.left=build(lo,m-1); n.right=build(m+1,hi); return n;
 }
}
