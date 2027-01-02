// LC 2096 Step-By-Step Directions From a Binary Tree Node to Another - Medium
// Problem (Hinglish): Start se dest tak ka rasta U/L/R me batao.
// Approach: Stack DFS se root->start aur root->dest paths nikalo, common prefix = LCA.
//   Start se LCA tak U, phir dest wala bacha hissa jodo.
// Time O(n), Space O(n). Key learning: Do root-paths ka common prefix hi LCA hai.
// LeetCode pe sirf Solution class paste karni hai, TreeNode waha already hota hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public String getDirections(TreeNode root,int startValue,int destValue){
  String startPath=pathTo(root,startValue);
  String destPath=pathTo(root,destValue);
  int i=0;
  while(i<startPath.length()&&i<destPath.length()&&startPath.charAt(i)==destPath.charAt(i)) i++; // LCA tak common
  StringBuilder ans=new StringBuilder();
  for(int j=i;j<startPath.length();j++) ans.append('U'); // upar LCA tak
  ans.append(destPath.substring(i)); // phir neeche dest tak
  return ans.toString();
 }
 private String pathTo(TreeNode root,int target){
  Deque<TreeNode> nodes=new ArrayDeque<>(); Deque<String> paths=new ArrayDeque<>();
  nodes.push(root); paths.push("");
  while(!nodes.isEmpty()){
   TreeNode node=nodes.pop(); String path=paths.pop();
   if(node.val==target) return path;
   if(node.left!=null){ nodes.push(node.left); paths.push(path+"L"); }
   if(node.right!=null){ nodes.push(node.right); paths.push(path+"R"); }
  }
  return "";
 }
}
