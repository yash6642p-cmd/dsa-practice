// LC 1110 Delete Nodes And Return Forest - Medium
// Problem (Hinglish): Diye gaye values wale nodes delete karo, bache hue trees ke roots batao.
// Approach: Postorder DFS, pehle bacche process karo. Node delete ho to bacche naye roots, parent ko null.
// Time O(n), Space O(h). Key learning: Delete ka faisla baccho ke baad, isliye postorder.
// LeetCode pe sirf Solution class paste karni hai, TreeNode waha already hota hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 private Set<Integer> delete=new HashSet<>();
 private List<TreeNode> forest=new ArrayList<>();
 public List<TreeNode> delNodes(TreeNode root,int[] to_delete){
  for(int v:to_delete) delete.add(v);
  TreeNode r=dfs(root);
  if(r!=null) forest.add(r); // root bacha to wo bhi ek tree hai
  return forest;
 }
 private TreeNode dfs(TreeNode node){
  if(node==null) return null;
  node.left=dfs(node.left);   // pehle bacche saaf karo
  node.right=dfs(node.right);
  if(delete.contains(node.val)){
   if(node.left!=null) forest.add(node.left);   // bacche ab khud roots hain
   if(node.right!=null) forest.add(node.right);
   return null; // parent se connection tod do
  }
  return node;
 }
}
