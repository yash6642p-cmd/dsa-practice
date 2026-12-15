// LC 257 Binary Tree Paths - Easy
// Problem (Hinglish): Root se har leaf tak ka path "1->2->5" format me return karo.
// Approach: Stack me node ke saath ab tak ka path rakho; leaf pe path answer me dalo.
// Time: O(n^2) worst (path string copy), Space: O(n)
// Key learning: Stack me node ke saath state bhi rakh sakte ho.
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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        if (root == null) return ans;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<String> paths = new ArrayDeque<>();
        nodes.push(root);
        paths.push(String.valueOf(root.val));
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            String path = paths.pop();
            if (node.left == null && node.right == null) ans.add(path); // leaf
            if (node.right != null) {
                nodes.push(node.right);
                paths.push(path + "->" + node.right.val);
            }
            if (node.left != null) { // left baad me push, pehle pop
                nodes.push(node.left);
                paths.push(path + "->" + node.left.val);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(1,
            new TreeNode(2, null, new TreeNode(5)), new TreeNode(3));
        System.out.println(sol.binaryTreePaths(root)); // [1->2->5, 1->3]
        System.out.println(sol.binaryTreePaths(new TreeNode(1))); // [1]
    }
}
