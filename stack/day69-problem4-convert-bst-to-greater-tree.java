// Day 69 Problem 4: Convert BST to Greater Tree (LC 538) - Medium
// Problem (Hinglish): Har node = original + usse badi saari values ka sum.
// Approach (Hinglish): Reverse inorder stack (right-root-left), running sum. LeetCode pe sirf Solution paste karna.
// Time: O(n), Space: O(h)
// Key learning: Reverse inorder = descending.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public TreeNode convertBST(TreeNode root){
        int total=0; Deque<TreeNode> st=new ArrayDeque<>(); TreeNode n=root;
        while(!st.isEmpty()||n!=null){
            while(n!=null){st.push(n); n=n.right;}
            n=st.pop(); total+=n.val; n.val=total; n=n.left;
        }
        return root;
    }
}
