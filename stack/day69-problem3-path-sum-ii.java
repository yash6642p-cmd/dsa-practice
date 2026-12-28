// Day 69 Problem 3: Path Sum II (LC 113) - Medium
// Problem (Hinglish): Root se leaf tak ke wo saare path do jinka sum targetSum ho.
// Approach (Hinglish): Stack me node+path+sum; right pehle push taaki left pehle nikle. LeetCode pe sirf Solution paste karna.
// Time: O(n^2) worst, Space: O(n)
// Key learning: Leaf + sum match = answer.
import java.util.*;
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
class Solution{
    public List<List<Integer>> pathSum(TreeNode root,int targetSum){
        List<List<Integer>> ans=new ArrayList<>(); if(root==null) return ans;
        Deque<Object[]> st=new ArrayDeque<>();
        st.push(new Object[]{root,new ArrayList<>(List.of(root.val)),root.val});
        while(!st.isEmpty()){Object[] cur=st.pop();TreeNode n=(TreeNode)cur[0];
            @SuppressWarnings("unchecked") List<Integer> path=(List<Integer>)cur[1]; int s=(Integer)cur[2];
            if(n.left==null&&n.right==null&&s==targetSum) ans.add(path);
            if(n.right!=null){List<Integer> p=new ArrayList<>(path);p.add(n.right.val);st.push(new Object[]{n.right,p,s+n.right.val});}
            if(n.left!=null){List<Integer> p=new ArrayList<>(path);p.add(n.left.val);st.push(new Object[]{n.left,p,s+n.left.val});}}
        return ans;
    }
}
