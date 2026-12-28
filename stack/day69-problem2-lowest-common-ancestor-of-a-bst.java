// Day 69 Problem 2: Lowest Common Ancestor of a BST (LC 235) - Medium
// Problem (Hinglish): BST me p aur q ka sabse neeche wala common ancestor dhundo.
// Approach (Hinglish): Dono chhote to left, dono bade to right; warna current hi LCA. LeetCode pe sirf Solution paste karna.
// Time: O(h), Space: O(1)
// Key learning: Split point hi LCA hai.
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public TreeNode lowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){
        TreeNode n=root;
        while(n!=null){
            if(p.val<n.val&&q.val<n.val) n=n.left;
            else if(p.val>n.val&&q.val>n.val) n=n.right;
            else return n;
        }
        return null;
    }
}
