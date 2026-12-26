// Day 67 Problem 5: Find Duplicate Subtrees (LC 652) - Medium
// Problem (Hinglish): Duplicate subtree shapes ka ek-ek root return karo.
// Approach (Hinglish): Postorder serialize "val,left,right", HashMap count; count == 2 pe answer me daalo.
// Time: O(n^2) worst | Space: O(n^2) worst
// Key learning: Subtree = string, duplicate = same string.
// NOTE: LeetCode pe sirf Solution class paste karni hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    private Map<String, Integer> counts = new HashMap<>();
    private List<TreeNode> ans = new ArrayList<>();
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        counts.clear(); ans.clear();
        dfs(root);
        return ans;
    }
    private String dfs(TreeNode node) {
        if (node == null) return "#";
        String key = node.val + "," + dfs(node.left) + "," + dfs(node.right);
        int c = counts.getOrDefault(key, 0) + 1;
        counts.put(key, c);
        if (c == 2) ans.add(node);
        return key;
    }
}

class Main {
    public static void main(String[] args) {
        TreeNode t = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), null),
            new TreeNode(3, new TreeNode(2, new TreeNode(4), null), new TreeNode(4)));
        for (TreeNode n : new Solution().findDuplicateSubtrees(t))
            System.out.print(n.val + " ");
        System.out.println(); // 4 2 (order alag ho sakta hai)
    }
}
