// Day 71 Problem 4: Pseudo-Palindromic Paths in a Binary Tree (LC 1457) - Medium
// Problem (Hinglish): Root-leaf paths jinhe rearrange karke palindrome ban sake, count karo.
// Approach: Stack DFS + parity bitmask; leaf pe max 1 bit on ho to valid.
// Time: O(n), Space: O(h). Key learning: bitmask parity trick.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode { int val; TreeNode left,right; TreeNode(int v){val=v;} }
class Solution {
    public int pseudoPalindromicPaths(TreeNode root) {
        int ans=0;
        Deque<TreeNode> nodes=new ArrayDeque<>(); Deque<Integer> masks=new ArrayDeque<>();
        nodes.push(root); masks.push(0);
        while(!nodes.isEmpty()){
            TreeNode node=nodes.pop(); int mask=masks.pop()^(1<<node.val);
            if(node.left==null&&node.right==null && (mask&(mask-1))==0) ans++;
            if(node.left!=null){ nodes.push(node.left); masks.push(mask); }
            if(node.right!=null){ nodes.push(node.right); masks.push(mask); }
        }
        return ans;
    }
}
