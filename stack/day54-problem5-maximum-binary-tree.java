// LC 654 Maximum Binary Tree - Medium
// Problem (Hinglish): Sabse bada element root, left hissa left subtree,
// right hissa right subtree - recursively yahi rule.
// Approach: Monotonic decreasing stack. Naye node ke liye chhote nodes
// pop karke left child, bache bade node ka right child ye node.
// Time: O(n), Space: O(n)
// Key learning: Decreasing stack Cartesian tree ek pass me bana deta hai.
// NOTE: LeetCode pe sirf Solution class paste karna; TreeNode wahan pehle se hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}

class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        Deque<TreeNode> stack = new ArrayDeque<>(); // decreasing values
        for (int num : nums) {
            TreeNode node = new TreeNode(num);
            TreeNode last = null;
            while (!stack.isEmpty() && stack.peek().val < num) {
                last = stack.pop();
            }
            node.left = last;
            if (!stack.isEmpty()) stack.peek().right = node;
            stack.push(node);
        }
        return stack.peekLast(); // stack ka bottom = root
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = sol.constructMaximumBinaryTree(new int[]{3,2,1,6,0,5});
        System.out.println(root.val);              // 6
        System.out.println(root.left.val);         // 3
        System.out.println(root.right.val);        // 5
        System.out.println(root.left.right.val);   // 2
        System.out.println(sol.constructMaximumBinaryTree(new int[]{3,2,1}).val); // 3
    }
}
