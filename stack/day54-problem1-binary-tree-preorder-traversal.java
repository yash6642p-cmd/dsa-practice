// LC 144 Binary Tree Preorder Traversal - Easy
// Problem (Hinglish): Tree ko Root -> Left -> Right order me ghum ke values return karo.
// Approach: Explicit stack. Root push, pop karke value lo, pehle right
// child push karo phir left, taaki left pehle pop ho (LIFO).
// Time: O(n), Space: O(n)
// Key learning: Recursion ka kaam stack se; order ulta push karna padta hai.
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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            ans.add(node.val);
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        System.out.println(sol.preorderTraversal(root)); // [1, 2, 3]
        System.out.println(sol.preorderTraversal(null)); // []
        System.out.println(sol.preorderTraversal(new TreeNode(1))); // [1]
    }
}
