// Day 71 Problem 2: Minimum Absolute Difference in BST (LC 530) - Easy
// Problem (Hinglish): Do alag nodes ka sabse chhota value difference batao.
// Approach: Inorder sorted; min diff adjacent pair me hoga, prev track karo.
// Time: O(n), Space: O(h). Key learning: sorted me min diff padosiyon me.
// LeetCode pe sirf Solution class paste karni hai.
import java.util.*;
class TreeNode { int val; TreeNode left,right; TreeNode(int v){val=v;} }
class Solution {
    public int getMinimumDifference(TreeNode root) {
        Integer prev=null; int ans=Integer.MAX_VALUE;
        Deque<TreeNode> st=new ArrayDeque<>(); TreeNode cur=root;
        while(cur!=null||!st.isEmpty()){
            while(cur!=null){ st.push(cur); cur=cur.left; }
            cur=st.pop();
            if(prev!=null) ans=Math.min(ans,cur.val-prev);
            prev=cur.val; cur=cur.right;
        }
        return ans;
    }
}
