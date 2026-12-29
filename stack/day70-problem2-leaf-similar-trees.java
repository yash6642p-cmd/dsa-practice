// Day 70 Problem 2: Leaf-Similar Trees (LC 872) - Easy
// Problem (Hinglish): Dono trees ki leaf sequence same hai ya nahi.
// Approach (Hinglish): Stack DFS, right pehle push taaki left pehle nikle. LeetCode pe sirf Solution paste karna.
// Time: O(n+m), Space: O(n+m)
// Key learning: Stack order ulta dalo, sahi order milega.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    private List<Integer> leaves(TreeNode root){
        List<Integer> res=new ArrayList<>(); Deque<TreeNode> st=new ArrayDeque<>(); if(root!=null) st.push(root);
        while(!st.isEmpty()){TreeNode n=st.pop();
            if(n.left==null&&n.right==null){res.add(n.val); continue;}
            if(n.right!=null) st.push(n.right); if(n.left!=null) st.push(n.left);}
        return res;
    }
    public boolean leafSimilar(TreeNode root1,TreeNode root2){return leaves(root1).equals(leaves(root2));}
}
