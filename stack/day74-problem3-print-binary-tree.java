// LC 655 Print Binary Tree - Medium
// Problem (Hinglish): Tree ko grid me print karo, har level ek row, node sahi column pe, baaki "".
// Approach: Height h, grid h x (2^h - 1). Stack me node+row+col rakho, bacche offset door rakho.
// Time O(2^h), Space O(2^h). Key learning: Har level pe column gap aadha hota hai.
// LeetCode pe sirf Solution class paste karni hai, TreeNode waha already hota hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public List<List<String>> printTree(TreeNode root){
  int h=height(root);
  int cols=(1<<h)-1;
  List<List<String>> grid=new ArrayList<>();
  for(int i=0;i<h;i++){ List<String> row=new ArrayList<>(); for(int j=0;j<cols;j++) row.add(""); grid.add(row); }
  Deque<TreeNode> nodes=new ArrayDeque<>(); Deque<Integer> rows=new ArrayDeque<>(), colSt=new ArrayDeque<>();
  nodes.push(root); rows.push(0); colSt.push((cols-1)/2); // root upar beech me
  while(!nodes.isEmpty()){
   TreeNode node=nodes.pop(); int row=rows.pop(), col=colSt.pop();
   grid.get(row).set(col,String.valueOf(node.val));
   if(row+1<h){
    int offset=1<<(h-row-2); // baccha kitna door
    if(node.left!=null){ nodes.push(node.left); rows.push(row+1); colSt.push(col-offset); }
    if(node.right!=null){ nodes.push(node.right); rows.push(row+1); colSt.push(col+offset); }
   }
  }
  return grid;
 }
 private int height(TreeNode node){
  return node==null?0:1+Math.max(height(node.left),height(node.right));
 }
}
