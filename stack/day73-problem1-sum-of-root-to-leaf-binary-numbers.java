// LC 1022 Sum of Root To Leaf Binary Numbers - Easy
// Problem (Hinglish): Root se leaf tak har path ek binary number hai, sabka sum batao.
// Approach: Stack me node ke saath abhi tak ka number rakho, naya bit = num*2+bit, leaf pe add karo.
// Time O(n), Space O(h). Key learning: Bit append karna matlab *2 + bit.
// LeetCode pe sirf Solution class paste karni hai, TreeNode waha already hota hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}TreeNode(int v,TreeNode l,TreeNode r){val=v;left=l;right=r;}}
class Solution{
 public int sumRootToLeaf(TreeNode root){
  int ans=0;
  Deque<TreeNode> st=new ArrayDeque<>(); Deque<Integer> nums=new ArrayDeque<>();
  st.push(root); nums.push(0);
  while(!st.isEmpty()){
   TreeNode node=st.pop(); int num=nums.pop();
   if(node==null) continue;
   num=num*2+node.val;
   if(node.left==null&&node.right==null) ans+=num;
   else{ if(node.left!=null){st.push(node.left);nums.push(num);} if(node.right!=null){st.push(node.right);nums.push(num);} }
  }
  return ans;
 }
}
