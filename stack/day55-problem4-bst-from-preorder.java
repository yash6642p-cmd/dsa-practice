// LC 1008 Construct Binary Search Tree from Preorder Traversal - Medium
// Problem (Hinglish): BST ki preorder list di hai, usi se original BST banao.
// Approach: Stack me decreasing path rakho. Pehla element root. Har agla
// value: agar stack top se chhota hai to uska left child, warna stack se
// pop karte jao jab tak bada element na mile - last popped ka right child.
// Time: O(n), Space: O(n) stack worst case
// Key learning: Preorder + BST property se tree ek hi pass me banta hai;
// stack "abhi khule hue" ancestors ko yaad rakhta hai.
// NOTE: LeetCode pe sirf Solution class paste karna; TreeNode wahan pehle se hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val; this.left = left; this.right = right;
    }
}

class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        for (int i = 1; i < preorder.length; i++) {
            TreeNode node = new TreeNode(preorder[i]);
            if (preorder[i] < stack.peek().val) {
                stack.peek().left = node;        // top se chhota = left child
            } else {
                TreeNode parent = null;
                while (!stack.isEmpty() && stack.peek().val < preorder[i])
                    parent = stack.pop();        // ye ancestors band ho gaye
                parent.right = node;             // last popped ka right child
            }
            stack.push(node);
        }
        return root;
    }

    static String levelOrder(TreeNode root) {
        // Test helper: BFS level order, null ke saath
        List<String> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node != null) {
                ans.add(String.valueOf(node.val));
                q.add(node.left);
                q.add(node.right);
            } else ans.add("null");
        }
        while (!ans.isEmpty() && ans.get(ans.size() - 1).equals("null"))
            ans.remove(ans.size() - 1);
        return ans.toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(levelOrder(sol.bstFromPreorder(new int[]{8, 5, 1, 7, 10, 12})));
        // [8, 5, 10, 1, 7, null, 12]
        System.out.println(levelOrder(sol.bstFromPreorder(new int[]{1, 3}))); // [1, null, 3]
        System.out.println(levelOrder(sol.bstFromPreorder(new int[]{5})));    // [5]
    }
}
