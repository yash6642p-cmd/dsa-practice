// LC 814 Binary Tree Pruning - Medium
// Problem (Hinglish): Jin subtrees me 1 nahi, unhe hata do.
// Approach: Postorder stack, bottom-up keep/null decide.
// Time O(n), Space O(n). Key learning: pruning bottom-up.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public TreeNode pruneTree(TreeNode root){
  if(root==null) return null;
  List<TreeNode> order=new ArrayList<>(); Deque<TreeNode> st=new ArrayDeque<>(); st.push(root);
  while(!st.isEmpty()){TreeNode n=st.pop();order.add(n);if(n.left!=null)st.push(n.left);if(n.right!=null)st.push(n.right);}
  Map<TreeNode,Boolean> keep=new IdentityHashMap<>();
  for(int i=order.size()-1;i>=0;i--){
   TreeNode n=order.get(i);
   boolean lk=n.left!=null&&keep.getOrDefault(n.left,false);
   boolean rk=n.right!=null&&keep.getOrDefault(n.right,false);
   if(n.left!=null&&!lk) n.left=null;
   if(n.right!=null&&!rk) n.right=null;
   keep.put(n,n.val==1||lk||rk);
  }
  return keep.get(root)?root:null;
 }
}
