// LC 1325 Delete Leaves With a Given Value - Medium
// Problem (Hinglish): Target value wale leaves delete karo, parent leaf ban jaye to use bhi check karo.
// Approach: Postorder DFS, pehle children saaf karo, fir leaf+target ho to null return karo.
// Time O(n), Space O(h). Key learning: Bottom-up kaam ke liye postorder.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public TreeNode removeLeafNodes(TreeNode root,int target){
  if(root==null) return null;
  root.left=removeLeafNodes(root.left,target);
  root.right=removeLeafNodes(root.right,target);
  if(root.left==null&&root.right==null&&root.val==target) return null;
  return root;
 }
}
