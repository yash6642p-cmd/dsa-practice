// LC 98 Validate Binary Search Tree - Medium
// Problem (Hinglish): Check karo tree valid BST hai ya nahi (left subtree ke SAARE
// nodes chhote, right ke SAARE bade - sirf direct bachche nahi).
// Approach: Iterative inorder stack; inorder strictly increasing hona chahiye.
// Time: O(n), Space: O(h)
// Key learning: Sirf parent-child compare galat hai; inorder ya (low, high) range sahi hai.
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
    public boolean isValidBST(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        long prev = Long.MIN_VALUE; // node value int range ke kinare pe ho sakti hai
        boolean first = true;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            if (!first && cur.val <= prev) return false; // inorder badhna chahiye
            first = false;
            prev = cur.val;
            cur = cur.right;
        }
        return true;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.isValidBST(
            new TreeNode(2, new TreeNode(1), new TreeNode(3)))); // true
        System.out.println(sol.isValidBST(new TreeNode(5, new TreeNode(1),
            new TreeNode(4, new TreeNode(3), new TreeNode(6))))); // false
        System.out.println(sol.isValidBST(new TreeNode(10, new TreeNode(5),
            new TreeNode(15, new TreeNode(6), new TreeNode(20))))); // false (classic trap)
    }
}
