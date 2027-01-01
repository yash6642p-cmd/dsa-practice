// LC 979 Distribute Coins in Binary Tree - Medium
// Problem (Hinglish): Har node pe exactly 1 coin karne ke minimum moves batao, coin parent-child edge se move hota hai.
// Approach: Postorder balance return karo (val-1+left+right), moves me abs(left)+abs(right) add karo.
// Time O(n), Space O(h). Key learning: Subtree balance = edge cross karne wale coins.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 private int moves;
 public int distributeCoins(TreeNode root){ moves=0; dfs(root); return moves; }
 private int dfs(TreeNode node){
  if(node==null) return 0;
  int left=dfs(node.left), right=dfs(node.right);
  moves+=Math.abs(left)+Math.abs(right);
  return node.val-1+left+right;
 }
}
