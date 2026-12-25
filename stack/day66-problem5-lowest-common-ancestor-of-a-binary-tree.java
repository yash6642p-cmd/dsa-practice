// Day 66 Problem 5: LC 236 Lowest Common Ancestor of a Binary Tree (Medium) — Stack
// Problem (Hinglish): p aur q ka sabse deep common ancestor nikalo; node khud apna descendant hai.
// Approach (Hinglish): Stack DFS se parent map banao, p ke ancestors set me daalo, q ko upar chadhao — pehla common node LCA hai.
// Time: O(n) | Space: O(n)
// Key learning: Parent-map + ancestor-set iterative LCA hai, recursion jitna hi saaf.
// NOTE: LeetCode pe TreeNode pehle se diya hota hai — wahan sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        parent.put(root, null);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!parent.containsKey(p) || !parent.containsKey(q)) {
            TreeNode node = stack.pop();
            if (node.left != null) { parent.put(node.left, node); stack.push(node.left); }
            if (node.right != null) { parent.put(node.right, node); stack.push(node.right); }
        }
        Set<TreeNode> ancestors = new HashSet<>();
        TreeNode node = p;
        while (node != null) { ancestors.add(node); node = parent.get(node); }
        node = q;
        while (!ancestors.contains(node)) node = parent.get(node);
        return node;
    }
    public static void main(String[] args) {
        TreeNode n4 = new TreeNode(4);
        TreeNode n5 = new TreeNode(5, new TreeNode(6),
            new TreeNode(2, new TreeNode(7), n4));
        TreeNode n1 = new TreeNode(1, new TreeNode(0), new TreeNode(8));
        TreeNode root = new TreeNode(3, n5, n1);
        Solution sol = new Solution();
        System.out.println(sol.lowestCommonAncestor(root, n5, n1).val); // 3
        System.out.println(sol.lowestCommonAncestor(root, n5, n4).val); // 5
    }
}
