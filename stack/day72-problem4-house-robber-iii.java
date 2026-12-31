// LC 337 House Robber III - Medium
// Problem (Hinglish): Parent-child dono rob nahi, max paisa batao.
// Approach: Postorder stack, har node (rob, skip) pair.
// Time O(n), Space O(n). Key learning: tree DP state pair.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public int rob(TreeNode root){
  if(root==null) return 0;
  List<TreeNode> order=new ArrayList<>(); Deque<TreeNode> st=new ArrayDeque<>(); st.push(root);
  while(!st.isEmpty()){TreeNode n=st.pop();order.add(n);if(n.left!=null)st.push(n.left);if(n.right!=null)st.push(n.right);}
  Map<TreeNode,int[]> dp=new IdentityHashMap<>();
  for(int i=order.size()-1;i>=0;i--){
   TreeNode n=order.get(i);
   int[] l=n.left==null?new int[]{0,0}:dp.get(n.left);
   int[] r=n.right==null?new int[]{0,0}:dp.get(n.right);
   dp.put(n,new int[]{n.val+l[1]+r[1],Math.max(l[0],l[1])+Math.max(r[0],r[1])});
  }
  int[] a=dp.get(root); return Math.max(a[0],a[1]);
 }
}
