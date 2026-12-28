// Day 69 Problem 1: Subtree of Another Tree (LC 572) - Easy
// Problem (Hinglish): Check karo subRoot, root ke kisi node se pura-pura same tree hai ya nahi.
// Approach (Hinglish): Stack se har node ghumo; value match pe pair-stack se exact match check karo. LeetCode pe sirf Solution paste karna, TreeNode wahi deta hai.
// Time: O(n*m) worst, Space: O(n)
// Key learning: Traversal stack + pair-stack.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    private boolean same(TreeNode a,TreeNode b){
        Deque<TreeNode[]> st=new ArrayDeque<>(); st.push(new TreeNode[]{a,b});
        while(!st.isEmpty()){TreeNode[] p=st.pop();TreeNode x=p[0],y=p[1];
            if(x==null&&y==null) continue;
            if(x==null||y==null||x.val!=y.val) return false;
            st.push(new TreeNode[]{x.left,y.left}); st.push(new TreeNode[]{x.right,y.right});}
        return true;
    }
    public boolean isSubtree(TreeNode root,TreeNode subRoot){
        Deque<TreeNode> st=new ArrayDeque<>(); if(root!=null) st.push(root);
        while(!st.isEmpty()){TreeNode n=st.pop();
            if(n.val==subRoot.val&&same(n,subRoot)) return true;
            if(n.left!=null) st.push(n.left); if(n.right!=null) st.push(n.right);}
        return false;
    }
}
