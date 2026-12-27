// Day 68 Problem 1: Same Tree (LC 100) - Easy
// Problem (Hinglish): Kya do binary trees structure aur value dono me bilkul same hai?
// Approach (Hinglish): Stack me node pairs daalo, ek-ek pop karke compare karo; mismatch mile to false, stack khali to true.
// Time: O(n) | Space: O(h)
// Key learning: Pair-stack se do trees saath compare hote hai.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Deque<TreeNode[]> stack = new ArrayDeque<>();
        stack.push(new TreeNode[]{p, q});
        while (!stack.isEmpty()) {
            TreeNode[] pair = stack.pop();
            TreeNode a = pair[0], b = pair[1];
            if (a == null && b == null) continue;
            if (a == null || b == null || a.val != b.val) return false;
            stack.push(new TreeNode[]{a.left, b.left});
            stack.push(new TreeNode[]{a.right, b.right});
        }
        return true;
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode t2 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println(s.isSameTree(t1, t2)); // true
        System.out.println(s.isSameTree(new TreeNode(1, new TreeNode(2), null),
                                        new TreeNode(1, null, new TreeNode(2)))); // false
    }
}
