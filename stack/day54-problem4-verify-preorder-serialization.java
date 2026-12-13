// LC 331 Verify Preorder Serialization of a Binary Tree - Medium
// Problem (Hinglish): Number = node, '#' = null. Kya ye sahi binary tree
// ki preorder serialization hai? Tree banana allowed nahi.
// Approach: Slot counting. Shuru me 1 slot. Har token 1 slot khaata hai,
// number node 2 naye slot deta hai, '#' kuch nahi. Negative ya bacha = galat.
// Time: O(n), Space: O(1)
// Key learning: Har node ek jagah leta hai, do jagah banata hai.
class Solution {
    public boolean isValidSerialization(String preorder) {
        int slots = 1;
        for (String token : preorder.split(",")) {
            slots--;
            if (slots < 0) return false;
            if (!token.equals("#")) slots += 2;
        }
        return slots == 0;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.isValidSerialization("9,3,4,#,#,1,#,#,2,#,6,#,#")); // true
        System.out.println(sol.isValidSerialization("1,#"));     // false
        System.out.println(sol.isValidSerialization("9,#,#,1")); // false
        System.out.println(sol.isValidSerialization("#"));       // true
    }
}
