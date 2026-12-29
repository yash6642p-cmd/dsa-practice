// Day 70 Problem 1: Binary Tree Tilt (LC 563) - Easy
// Problem (Hinglish): Har node ka tilt = |left sum - right sum|, total return karo.
// Approach (Hinglish): Stack se order banao, reverse karke neeche se subtree sum + tilt. LeetCode pe sirf Solution paste karna.
// Time: O(n), Space: O(n)
// Key learning: Postorder = stack order ko reverse kar do.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public int findTilt(TreeNode root){
        if(root==null) return 0;
        List<TreeNode> order=new ArrayList<>(); Deque<TreeNode> st=new ArrayDeque<>(); st.push(root);
        while(!st.isEmpty()){TreeNode n=st.pop(); order.add(n);
            if(n.left!=null) st.push(n.left); if(n.right!=null) st.push(n.right);}
        Map<TreeNode,Integer> sums=new IdentityHashMap<>(); int total=0;
        for(int i=order.size()-1;i>=0;i--){TreeNode n=order.get(i);
            int l=n.left==null?0:sums.get(n.left), r=n.right==null?0:sums.get(n.right);
            total+=Math.abs(l-r); sums.put(n,n.val+l+r);}
        return total;
    }
}
