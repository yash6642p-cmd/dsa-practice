// Day 65 Problem 3: LC 114 Flatten Binary Tree to Linked List (Medium) — Stack
// Problem (Hinglish): Tree ko preorder order me ek right-only linked list me badal do, left hamesha null.
// Approach (Hinglish): Stack se iterative preorder chalao — right child pehle push, left baad me, taaki left pehle pop ho. Pichle node ka right current se jodo.
// Time: O(n) | Space: O(n)
// Key learning: Stack preorder = right push pehle, left pop pehle.
// Note: LeetCode pe sirf Solution class paste karni hai, TreeNode waha milta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}

class Solution {
    public void flatten(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        TreeNode prev = null;
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (cur.right != null) stack.push(cur.right);
            if (cur.left != null) stack.push(cur.left);
            if (prev != null) { prev.right = cur; prev.left = null; }
            prev = cur;
        }
        prev.right = null; prev.left = null;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                                        new TreeNode(5, null, new TreeNode(6)));
        new Solution().flatten(root);
        for (TreeNode cur = root; cur != null; cur = cur.right) System.out.print(cur.val + " ");
        System.out.println(); // 1 2 3 4 5 6
    }
}
