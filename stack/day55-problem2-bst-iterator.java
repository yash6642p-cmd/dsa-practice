// LC 173 Binary Search Tree Iterator - Medium
// Problem (Hinglish): BST ke liye iterator banao - next() inorder ka agla
// (chhota se bada) element de, hasNext() bataye ki aur bacha hai ya nahi.
// Approach: Poori list pehle mat banao. Stack me sirf left spine rakho:
// constructor me root se leftmost tak push. next() me pop karo, phir uske
// right child ki left spine push kar do. Stack top = agla sabse chhota.
// Time: next() average O(1), hasNext() O(1); Space: O(h)
// Key learning: Lazy traversal - kaam utna hi karo jitna manga gaya hai.
// NOTE: LeetCode pe sirf BSTIterator class paste karna; TreeNode wahan pehle se hai.
import java.util.*;

class TreeNode {
    int val; TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val; this.left = left; this.right = right;
    }
}

class BSTIterator {
    private Deque<TreeNode> stack = new ArrayDeque<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {          // left spine push karo
            stack.push(node);
            node = node.left;
        }
    }

    public int next() {
        TreeNode node = stack.pop();    // top = agla sabse chhota
        pushLeft(node.right);           // right subtree ki left spine taiyaar rakho
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(7, new TreeNode(3),
                new TreeNode(15, new TreeNode(9), new TreeNode(20)));
        BSTIterator it = new BSTIterator(root);
        System.out.println(it.next());    // 3
        System.out.println(it.next());    // 7
        System.out.println(it.hasNext()); // true
        System.out.println(it.next());    // 9
        System.out.println(it.hasNext()); // true
        System.out.println(it.next());    // 15
        System.out.println(it.hasNext()); // true
        System.out.println(it.next());    // 20
        System.out.println(it.hasNext()); // false
    }
}
