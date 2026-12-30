// Day 71 Problem 1: Find Mode in Binary Search Tree (LC 501) - Easy
// Problem (Hinglish): BST me sabse zyada baar aane wali value(s) return karo.
// Approach: Inorder sorted hota hai; stack se iterative inorder, run count track karo.
// Time: O(n), Space: O(h). Key learning: BST inorder = sorted order.
// LeetCode pe sirf Solution class paste karni hai, TreeNode wahan pehle se hai.
import java.util.*;
class TreeNode { int val; TreeNode left,right; TreeNode(int v){val=v;} }
class Solution {
    public int[] findMode(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        Integer prev=null; int run=0,best=0;
        Deque<TreeNode> st=new ArrayDeque<>(); TreeNode cur=root;
        while(cur!=null||!st.isEmpty()){
            while(cur!=null){ st.push(cur); cur=cur.left; }
            cur=st.pop();
            run=(prev!=null&&prev==cur.val)?run+1:1;
            if(run>best){ best=run; ans.clear(); ans.add(cur.val); }
            else if(run==best) ans.add(cur.val);
            prev=cur.val; cur=cur.right;
        }
        int[] out=new int[ans.size()];
        for(int i=0;i<ans.size();i++) out[i]=ans.get(i);
        return out;
    }
}
