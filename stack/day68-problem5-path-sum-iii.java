// Day 68 Problem 5: Path Sum III (LC 437) - Medium
// Problem (Hinglish): Upar-se-neeche wale kitne paths ka sum targetSum hai? Root/leaf zaroori nahi.
// Approach (Hinglish): Prefix sum trick — currentSum - target pehle kitni baar aaya, utne path. Backtrack pe count ghata do.
// Time: O(n) | Space: O(h)
// Key learning: Subarray prefix trick tree path pe bhi chalta hai.
// NOTE: LeetCode pe sirf Solution class paste karni hai, TreeNode wahi deta hai. Sum long me rakho, int overflow ho sakta hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int v) { val = v; }
    TreeNode(int v, TreeNode l, TreeNode r) { val = v; left = l; right = r; }
}

class Solution {
    private int ans;
    private Map<Long, Integer> counts;
    public int pathSum(TreeNode root, int targetSum) {
        ans = 0;
        counts = new HashMap<>();
        counts.put(0L, 1); // khali prefix
        dfs(root, 0L, targetSum);
        return ans;
    }
    private void dfs(TreeNode node, long parentSum, int target) {
        if (node == null) return;
        long cur = parentSum + node.val;
        ans += counts.getOrDefault(cur - target, 0);
        counts.put(cur, counts.getOrDefault(cur, 0) + 1);
        dfs(node.left, cur, target);
        dfs(node.right, cur, target);
        counts.put(cur, counts.get(cur) - 1); // wapas jaate time saaf karo
    }
}

class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode t1 = new TreeNode(10,
            new TreeNode(5, new TreeNode(3, new TreeNode(3), new TreeNode(-2)),
                            new TreeNode(2, null, new TreeNode(1))),
            new TreeNode(-3, null, new TreeNode(11)));
        System.out.println(s.pathSum(t1, 8)); // 3
        System.out.println(s.pathSum(new TreeNode(1), 1)); // 1
    }
}
