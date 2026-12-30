// Day 71 Problem 3: Binary Search Tree to Greater Sum Tree (LC 1038) - Medium
// Problem (Hinglish): Har node ko usse badi/barabar values ke sum se badal do.
// Approach: Reverse inorder (right-node-left), running sum rakho.
// Time: O(n), Space: O(h). Key learning: reverse inorder = descending.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode { int val; TreeNode left,right; TreeNode(int v){val=v;} }
class Solution {
    public TreeNode bstToGst(TreeNode root) {
        int total=0; Deque<TreeNode> st=new ArrayDeque<>(); TreeNode cur=root;
        while(cur!=null||!st.isEmpty()){
            while(cur!=null){ st.push(cur); cur=cur.right; }
            cur=st.pop(); total+=cur.val; cur.val=total; cur=cur.left;
        }
        return root;
    }
}
