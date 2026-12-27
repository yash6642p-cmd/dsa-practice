// Day 68 Problem 2: Merge Two Binary Trees (LC 617) - Easy
// Problem (Hinglish): Do trees overlap karo, dono node ho to value jodo, ek ho to wahi lo.
// Approach (Hinglish): Stack me (node1, node2, mergedNode) rakho, bacche bana-bana ke aage badho.
// Time: O(n) | Space: O(h)
// Key learning: Ek-side-wala subtree as-is le sakte ho.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) return root2;
        if (root2 == null) return root1;
        TreeNode root = new TreeNode(root1.val + root2.val);
        Deque<TreeNode[]> stack = new ArrayDeque<>();
        stack.push(new TreeNode[]{root1, root2, root});
        while (!stack.isEmpty()) {
            TreeNode[] cur = stack.pop();
            TreeNode a = cur[0], b = cur[1], merged = cur[2];
            if (a.left != null && b.left != null) {
                merged.left = new TreeNode(a.left.val + b.left.val);
                stack.push(new TreeNode[]{a.left, b.left, merged.left});
            } else {
                merged.left = (a.left != null) ? a.left : b.left;
            }
            if (a.right != null && b.right != null) {
                merged.right = new TreeNode(a.right.val + b.right.val);
                stack.push(new TreeNode[]{a.right, b.right, merged.right});
            } else {
                merged.right = (a.right != null) ? a.right : b.right;
            }
        }
        return root;
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t1 = new TreeNode(1, new TreeNode(3, new TreeNode(5), null), new TreeNode(2));
        TreeNode t2 = new TreeNode(2, new TreeNode(1, null, new TreeNode(4)),
                                   new TreeNode(3, null, new TreeNode(7)));
        TreeNode merged = s.mergeTrees(t1, t2);
        System.out.println(merged.val);        // 3
        System.out.println(merged.left.val);   // 4
        System.out.println(merged.right.val);  // 5
    }
}
