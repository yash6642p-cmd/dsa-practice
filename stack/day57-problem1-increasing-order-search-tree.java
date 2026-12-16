// LC 897 Increasing Order Search Tree - Easy
// Problem (Hinglish): BST ko sorted chain banao - har node ka left null, sirf right child.
// Approach: Stack se iterative inorder (BST inorder = sorted), har node ko chain me jodo.
// Time: O(n), Space: O(h)
// Key learning: BST + inorder = sorted sequence.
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
    public TreeNode increasingBST(TreeNode root) {
        TreeNode dummy = new TreeNode(0); // dummy head
        TreeNode prev = dummy;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (!stack.isEmpty() || curr != null) {
            while (curr != null) {        // left spine stack me
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();           // sabse chhota bacha node
            TreeNode right = curr.right;  // right pehle save karo
            curr.left = null;
            curr.right = null;
            prev.right = curr;            // chain me jodo
            prev = curr;
            curr = right;
        }
        return dummy.right;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(5,
            new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4)),
            new TreeNode(6, null, new TreeNode(8, new TreeNode(7), new TreeNode(9))));
        TreeNode node = sol.increasingBST(root);
        while (node != null) { System.out.print(node.val + " "); node = node.right; }
        System.out.println(); // 1 2 3 4 5 6 7 8 9
    }
}
