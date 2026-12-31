// LC 108 Convert Sorted Array to Binary Search Tree - Easy
// Problem (Hinglish): Sorted array se height-balanced BST banao.
// Approach: Middle root, halves subtrees; stack se ranges process (iterative).
// Time O(n), Space O(log n) stack. Key learning: mid root = balanced.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
 static class Task{int lo,hi;TreeNode parent;boolean left;Task(int l,int h,TreeNode p,boolean lf){lo=l;hi=h;parent=p;left=lf;}}
 public TreeNode sortedArrayToBST(int[] nums){
  if(nums.length==0) return null;
  int mid=(nums.length-1)/2; TreeNode root=new TreeNode(nums[mid]);
  Deque<Task> st=new ArrayDeque<>();
  st.push(new Task(0,mid-1,root,true)); st.push(new Task(mid+1,nums.length-1,root,false));
  while(!st.isEmpty()){
   Task t=st.pop(); if(t.lo>t.hi) continue;
   int m=(t.lo+t.hi)/2; TreeNode node=new TreeNode(nums[m]);
   if(t.left) t.parent.left=node; else t.parent.right=node;
   st.push(new Task(t.lo,m-1,node,true)); st.push(new Task(m+1,t.hi,node,false));
  } return root;
 }
}
