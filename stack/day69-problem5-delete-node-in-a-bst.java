// Day 69 Problem 5: Delete Node in a BST (LC 450) - Medium
// Problem (Hinglish): BST se key wala node delete karke BST property bachao.
// Approach (Hinglish): Ek child to wahi upar; dono hai to successor (right ka sabse chhota) copy + delete. LeetCode pe sirf Solution paste karna.
// Time: O(h), Space: O(h)
// Key learning: Successor copy trick.
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public TreeNode deleteNode(TreeNode root,int key){
        if(root==null) return null;
        if(key<root.val) root.left=deleteNode(root.left,key);
        else if(key>root.val) root.right=deleteNode(root.right,key);
        else{
            if(root.left==null) return root.right;
            if(root.right==null) return root.left;
            TreeNode succ=root.right; while(succ.left!=null) succ=succ.left;
            root.val=succ.val; root.right=deleteNode(root.right,succ.val);
        }
        return root;
    }
}
