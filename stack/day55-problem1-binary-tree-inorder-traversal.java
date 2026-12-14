// LC 94 Binary Tree Inorder Traversal - Easy
// Problem (Hinglish): Tree ko Left -> Root -> Right order me ghum ke values return karo.
// Approach: Explicit stack. Left jaate hue nodes push karo, phir pop karke
// value lo aur right subtree me jao. Yahi recursion ka stack version hai.
// Time: O(n), Space: O(h) stack (h = tree height)
// Key learning: BST pe inorder hamesha sorted order deta hai - aaj ke Problem 2 ki neev yahi hai.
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {       // leftmost tak jao, raste ke nodes push
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();          // sabse left wala node ab visit karo
            ans.add(cur.val);
            cur = cur.right;            // ab uske right subtree ki baari
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        System.out.println(sol.inorderTraversal(root)); // [1, 3, 2]
        System.out.println(sol.inorderTraversal(null)); // []
        System.out.println(sol.inorderTraversal(new TreeNode(1))); // [1]
    }
}
