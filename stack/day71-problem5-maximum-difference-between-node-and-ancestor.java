// Day 71 Problem 5: Maximum Difference Between Node and Ancestor (LC 1026) - Medium
// Problem (Hinglish): Ancestor-descendant ka sabse bada absolute difference batao.
// Approach: Stack DFS me path ka min/max rakho, har node pe answer update karo.
// Time: O(n), Space: O(h). Key learning: path min/max hi kaafi hai.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode { int val; TreeNode left,right; TreeNode(int v){val=v;} }
class Solution {
    public int maxAncestorDiff(TreeNode root) {
        int ans=0;
        Deque<TreeNode> nodes=new ArrayDeque<>(); Deque<int[]> ranges=new ArrayDeque<>();
        nodes.push(root); ranges.push(new int[]{root.val,root.val});
        while(!nodes.isEmpty()){
            TreeNode node=nodes.pop(); int[] r=ranges.pop();
            ans=Math.max(ans,Math.max(node.val-r[0],r[1]-node.val));
            int lo=Math.min(r[0],node.val), hi=Math.max(r[1],node.val);
            if(node.left!=null){ nodes.push(node.left); ranges.push(new int[]{lo,hi}); }
            if(node.right!=null){ nodes.push(node.right); ranges.push(new int[]{lo,hi}); }
        }
        return ans;
    }
}
