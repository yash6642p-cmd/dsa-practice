// Day 68 Problem 3: Search in a Binary Search Tree (LC 700) - Easy
// Problem (Hinglish): BST me value dhundho, mile to node return karo warna null.
// Approach (Hinglish): Root se chalo — target chhota to left, bada to right, barabar to mil gaya.
// Time: O(h) | Space: O(1)
// Key learning: BST search binary search jaisa hai.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        TreeNode node = root;
        while (node != null) {
            if (val == node.val) return node;
            node = (val < node.val) ? node.left : node.right;
        }
        return null;
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)), new TreeNode(7));
        System.out.println(s.searchBST(root, 2).val); // 2
        System.out.println(s.searchBST(root, 5));     // null
    }
}
