// Day 67 Problem 3: Two Sum IV - Input is a BST (LC 653) - Easy
// Problem (Hinglish): BST me do alag nodes ka sum k hai kya?
// Approach (Hinglish): Inorder stack se sorted list, phir two-pointer.
// Time: O(n) | Space: O(n)
// Key learning: BST inorder = sorted.
// NOTE: LeetCode pe sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> vals = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (!stack.isEmpty() || cur != null) {
            while (cur != null) { stack.push(cur); cur = cur.left; }
            cur = stack.pop();
            vals.add(cur.val);
            cur = cur.right;
        }
        int i = 0, j = vals.size() - 1;
        while (i < j) {
            int sum = vals.get(i) + vals.get(j);
            if (sum == k) return true;
            if (sum < k) i++; else j--;
        }
        return false;
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t = new TreeNode(5, new TreeNode(3, new TreeNode(2), new TreeNode(4)),
                new TreeNode(6, null, new TreeNode(7)));
        System.out.println(s.findTarget(t, 9));  // true
        System.out.println(s.findTarget(t, 28)); // false
    }
}
