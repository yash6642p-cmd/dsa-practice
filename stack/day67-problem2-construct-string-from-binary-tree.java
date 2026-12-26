// Day 67 Problem 2: Construct String from Binary Tree (LC 606) - Easy
// Problem (Hinglish): Preorder string banao brackets ke saath; right hai par left nahi to "()" lagao.
// Approach (Hinglish): Recursion (call stack) — value, phir left bracket, phir right bracket, rules ke hisaab se.
// Time: O(n) | Space: O(h)
// Key learning: Sirf right-child wala case tricky hai.
// NOTE: LeetCode pe sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public String tree2str(TreeNode root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        dfs(root, sb);
        return sb.toString();
    }
    private void dfs(TreeNode node, StringBuilder sb) {
        sb.append(node.val);
        if (node.left == null && node.right == null) return;
        sb.append("(");
        if (node.left != null) dfs(node.left, sb);
        sb.append(")");
        if (node.right != null) {
            sb.append("(");
            dfs(node.right, sb);
            sb.append(")");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t1 = new TreeNode(1, new TreeNode(2, new TreeNode(4), null), new TreeNode(3));
        System.out.println(s.tree2str(t1)); // 1(2(4))(3)
        TreeNode t2 = new TreeNode(1, new TreeNode(2, null, new TreeNode(4)), new TreeNode(3));
        System.out.println(s.tree2str(t2)); // 1(2()(4))(3)
    }
}
