// LC 783 Minimum Distance Between BST Nodes - Easy
// Problem (Hinglish): BST me kisi bhi do nodes ka minimum absolute difference batao.
// Approach: Stack se iterative inorder (sorted), adjacent diff track karo.
// Time O(n), Space O(h). Key learning: BST inorder sorted hota hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public int minDiffInBST(TreeNode root){
  Deque<TreeNode> st=new ArrayDeque<>(); TreeNode cur=root; Integer prev=null; int ans=Integer.MAX_VALUE;
  while(!st.isEmpty()||cur!=null){
   while(cur!=null){st.push(cur);cur=cur.left;}
   cur=st.pop();
   if(prev!=null) ans=Math.min(ans,cur.val-prev);
   prev=cur.val; cur=cur.right;
  } return ans;
 }
}
