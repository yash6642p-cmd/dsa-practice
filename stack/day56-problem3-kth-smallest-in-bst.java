// LC 230 Kth Smallest Element in a BST - Medium
// Problem (Hinglish): BST ka k-th sabse chhota element return karo (1-indexed).
// Approach: BST ka inorder sorted hota hai. Iterative inorder stack, har pop pe
// k ghatao; k == 0 hote hi wahi answer, pura tree ghumne ki zaroorat nahi.
// Time: O(h + k), Space: O(h)
// Key learning: BST + inorder = sorted array, early stop possible hai.
// NOTE: LeetCode pe sirf Solution class paste karna; TreeNode wahan pehle se hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val; this.left = left; this.right = right;
    }
}

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {        // leftmost tak push
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();           // inorder me agla sabse chhota
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1; // k valid hota hai
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(3,
            new TreeNode(1, null, new TreeNode(2)), new TreeNode(4));
        System.out.println(sol.kthSmallest(root, 1)); // 1
        TreeNode root2 = new TreeNode(5,
            new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4)),
            new TreeNode(6));
        System.out.println(sol.kthSmallest(root2, 3)); // 3
    }
}
