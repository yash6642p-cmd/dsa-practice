// LC 145 Binary Tree Postorder Traversal - Easy
// Problem (Hinglish): Tree ko Left -> Right -> Root order me ghum ke values return karo.
// Approach: Ek stack se Root -> Right -> Left order nikalo, phir reverse kar do.
// Time: O(n), Space: O(n)
// Key learning: Postorder = reverse(modified preorder).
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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            ans.add(node.val);                       // pehle root
            if (node.left != null) stack.push(node.left);   // left pehle push
            if (node.right != null) stack.push(node.right); // right pehle pop hoga
        }
        Collections.reverse(ans); // Root-Right-Left ulta = Left-Right-Root
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        System.out.println(sol.postorderTraversal(root)); // [3, 2, 1]
        System.out.println(sol.postorderTraversal(null)); // []
        System.out.println(sol.postorderTraversal(new TreeNode(1))); // [1]
    }
}
