// Day 66 Problem 4: LC 129 Sum Root to Leaf Numbers (Medium) — Stack
// Problem (Hinglish): Root se leaf tak har path ek number hai; saare path-numbers ka sum nikalo.
// Approach (Hinglish): Stack me (node, running number) rakho; num = num*10 + val; leaf pe sum me jodo.
// Time: O(n) | Space: O(h)
// Key learning: Iterative DFS me stack me node ke saath path-state bhi rakho.
// NOTE: LeetCode pe TreeNode pehle se diya hota hai — wahan sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}

class Solution {
    public int sumNumbers(TreeNode root) {
        if (root == null) return 0;
        int total = 0;
        Deque<Object[]> stack = new ArrayDeque<>();
        stack.push(new Object[]{root, 0});
        while (!stack.isEmpty()) {
            Object[] cur = stack.pop();
            TreeNode node = (TreeNode) cur[0];
            int num = (int) cur[1] * 10 + node.val;
            if (node.left == null && node.right == null) total += num;
            if (node.right != null) stack.push(new Object[]{node.right, num});
            if (node.left != null) stack.push(new Object[]{node.left, num});
        }
        return total;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.sumNumbers(new TreeNode(1, new TreeNode(2), new TreeNode(3)))); // 25
        TreeNode t = new TreeNode(4, new TreeNode(9, new TreeNode(5), new TreeNode(1)), new TreeNode(0));
        System.out.println(sol.sumNumbers(t)); // 1026
    }
}
