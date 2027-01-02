// LC 96 Unique Binary Search Trees - Medium
// Problem (Hinglish): 1 se n tak ke numbers se kitne alag BST ban sakte hain, count batao.
// Approach: Har number ko root banao; left choices * right choices jodo. DP (Catalan) se chhote answers reuse karo.
// Time O(n^2), Space O(n). Key learning: Root fix karte hi problem do hisso me toot jata hai.
class Solution{
 public int numTrees(int n){
  int[] dp=new int[n+1];
  dp[0]=1; // khaali tree = ek valid choice
  for(int total=1;total<=n;total++){
   for(int root=1;root<=total;root++){
    int left=root-1, right=total-root;
    dp[total]+=dp[left]*dp[right]; // left-right independent, isliye multiply
   }
  }
  return dp[n];
 }
}
