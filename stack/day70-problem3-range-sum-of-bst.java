// Day 70 Problem 3: Range Sum of BST (LC 938) - Easy
// Problem (Hinglish): BST me [low, high] range ke values ka sum.
// Approach (Hinglish): Stack + BST pruning: chhota ho to right, bada ho to left. LeetCode pe sirf Solution paste karna.
// Time: O(n) worst, Space: O(n)
// Key learning: BST me bekaar side ghumna hi nahi padta.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public int rangeSumBST(TreeNode root,int low,int high){
        int total=0; Deque<TreeNode> st=new ArrayDeque<>(); if(root!=null) st.push(root);
        while(!st.isEmpty()){TreeNode n=st.pop();
            if(n.val<low){if(n.right!=null) st.push(n.right);}
            else if(n.val>high){if(n.left!=null) st.push(n.left);}
            else{total+=n.val; if(n.left!=null) st.push(n.left); if(n.right!=null) st.push(n.right);}}
        return total;
    }
}
