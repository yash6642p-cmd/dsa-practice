// Day 66 Problem 3: LC 110 Balanced Binary Tree (Easy) — Stack
// Problem (Hinglish): Har node ke left/right subtree height ka farak 1 se zyada na ho to tree balanced hai.
// Approach (Hinglish): Bottom-up height nikalo; unbalanced mile to -1 return karke fail signal upar bhejo.
// Time: O(n) | Space: O(h)
// Key learning: -1 fail-signal se ek pass me height + balance check dono ho jata hai.
// NOTE: LeetCode pe TreeNode pehle se diya hota hai — wahan sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}

class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }
    private int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        if (left == -1) return -1;
        int right = height(node.right);
        if (right == -1 || Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }
    public static void main(String[] args) {
        TreeNode t1 = new TreeNode(3, new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(new Solution().isBalanced(t1)); // true
        TreeNode t2 = new TreeNode(1,
            new TreeNode(2, new TreeNode(3, new TreeNode(4), new TreeNode(4)), new TreeNode(3)),
            new TreeNode(2));
        System.out.println(new Solution().isBalanced(t2)); // false
    }
}
