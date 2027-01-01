// LC 1372 Longest ZigZag Path in a Binary Tree - Medium
// Problem (Hinglish): Left-right alternate karte hue sabse lambi neeche jaane wali path ki length (edges) batao.
// Approach: Stack DFS, node ke saath left/right ending lengths rakho; left child (right+1,0), right child (0,left+1).
// Time O(n), Space O(n). Key learning: Sirf pichla direction matter karta hai, do counters kaafi hain.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public int longestZigZag(TreeNode root){
  int ans=0;
  Deque<Object[]> st=new ArrayDeque<>();
  st.push(new Object[]{root,0,0});
  while(!st.isEmpty()){
   Object[] cur=st.pop();
   TreeNode node=(TreeNode)cur[0]; int left=(int)cur[1], right=(int)cur[2];
   ans=Math.max(ans,Math.max(left,right));
   if(node.left!=null) st.push(new Object[]{node.left,right+1,0});
   if(node.right!=null) st.push(new Object[]{node.right,0,left+1});
  }
  return ans;
 }
}
