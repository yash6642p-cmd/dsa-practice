// LC 988 Smallest String Starting From Leaf - Medium
// Problem (Hinglish): Node value 0-25 letter hai, leaf se root tak ki sabse chhoti string batao.
// Approach: DFS me root-to-leaf path banao, leaf pe reverse karke minimum se compare karo.
// Time O(n*h), Space O(h). Key learning: Leaf-to-root = path ka reverse.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 private String ans=null;
 public String smallestFromLeaf(TreeNode root){ ans=null; dfs(root,new StringBuilder()); return ans; }
 private void dfs(TreeNode node,StringBuilder path){
  if(node==null) return;
  path.append((char)('a'+node.val));
  if(node.left==null&&node.right==null){
   String s=new StringBuilder(path).reverse().toString();
   if(ans==null||s.compareTo(ans)<0) ans=s;
  }else{
   dfs(node.left,path); dfs(node.right,path);
  }
  path.deleteCharAt(path.length()-1); // backtrack: apna letter hatao
 }
}
