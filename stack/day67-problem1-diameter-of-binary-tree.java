// Day 67 Problem 1: Diameter of Binary Tree (LC 543) - Easy
// Problem (Hinglish): Kisi bhi do nodes ke beech sabse lamba path (edges) kitna hai?
// Approach (Hinglish): Postorder DFS — har node pe left height + right height diameter candidate hai, max track karo, parent ko height return karo.
// Time: O(n) | Space: O(h)
// Key learning: Height return + side answer update pattern.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    private int ans = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        ans = 0;
        height(root);
        return ans;
    }
    private int height(TreeNode node) {
        if (node == null) return 0;
        int lh = height(node.left);
        int rh = height(node.right);
        ans = Math.max(ans, lh + rh); // is node se guzarne wala path
        return 1 + Math.max(lh, rh);
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t1 = new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5)), new TreeNode(3));
        System.out.println(s.diameterOfBinaryTree(t1)); // 3
        System.out.println(s.diameterOfBinaryTree(new TreeNode(1, new TreeNode(2), null))); // 1
    }
}
