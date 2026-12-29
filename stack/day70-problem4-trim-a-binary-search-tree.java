// Day 70 Problem 4: Trim a Binary Search Tree (LC 669) - Medium
// Problem (Hinglish): BST se [low, high] ke bahar wale nodes hata do.
// Approach (Hinglish): Root ko range me lao, phir stack se har child ko trim karo. LeetCode pe sirf Solution paste karna.
// Time: O(n), Space: O(n)
// Key learning: Hataaye node ki jagah uska sahi-side child aata hai.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public TreeNode trimBST(TreeNode root,int low,int high){
        while(root!=null&&(root.val<low||root.val>high))
            root=root.val<low?root.right:root.left;
        if(root==null) return null;
        Deque<TreeNode> st=new ArrayDeque<>(); st.push(root);
        while(!st.isEmpty()){TreeNode n=st.pop();
            while(n.left!=null&&n.left.val<low) n.left=n.left.right;
            while(n.right!=null&&n.right.val>high) n.right=n.right.left;
            if(n.left!=null) st.push(n.left);
            if(n.right!=null) st.push(n.right);}
        return root;
    }
}
