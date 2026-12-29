// Day 70 Problem 5: Count Good Nodes in Binary Tree (LC 1448) - Medium
// Problem (Hinglish): Node good agar raste me usse bada value nahi. Good nodes gino.
// Approach (Hinglish): Stack me node + raste ka max rakho. LeetCode pe sirf Solution paste karna.
// Time: O(n), Space: O(n)
// Key learning: Stack entry me extra state le jana powerful trick hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public int goodNodes(TreeNode root){
        int count=0; Deque<Object[]> st=new ArrayDeque<>(); st.push(new Object[]{root,root.val});
        while(!st.isEmpty()){Object[] p=st.pop(); TreeNode n=(TreeNode)p[0]; int mx=(Integer)p[1];
            if(n.val>=mx){count++; mx=n.val;}
            if(n.left!=null) st.push(new Object[]{n.left,mx});
            if(n.right!=null) st.push(new Object[]{n.right,mx});}
        return count;
    }
}
