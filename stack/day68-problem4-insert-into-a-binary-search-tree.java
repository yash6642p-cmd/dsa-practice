// Day 68 Problem 4: Insert into a Binary Search Tree (LC 701) - Medium
// Problem (Hinglish): BST me nayi value ghusao, rule na toote, root return karo.
// Approach (Hinglish): Search wala rasta lo, jahan khali jagah mile wahi naya node laga do.
// Time: O(h) | Space: O(1)
// Key learning: Insert = search + khali jagah pe chipkana.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        TreeNode node = root;
        while (true) {
            if (val < node.val) {
                if (node.left == null) { node.left = new TreeNode(val); break; }
                node = node.left;
            } else {
                if (node.right == null) { node.right = new TreeNode(val); break; }
                node = node.right;
            }
        }
        return root;
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)), new TreeNode(7));
        root = s.insertIntoBST(root, 5);
        System.out.println(root.right.left.val); // 5
        System.out.println(s.insertIntoBST(null, 10).val); // 10
    }
}
