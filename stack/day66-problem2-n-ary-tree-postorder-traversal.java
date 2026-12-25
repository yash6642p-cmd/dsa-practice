// Day 66 Problem 2: LC 590 N-ary Tree Postorder Traversal (Easy) — Stack
// Problem (Hinglish): N-ary tree ko postorder me do — pehle children, aakhir me node.
// Approach (Hinglish): Stack se node collect karo, children left-to-right push karo, aakhir me list reverse kar do.
// Time: O(n) | Space: O(n)
// Key learning: Postorder = reverse(node-first, right-to-left) traversal.
// NOTE: LeetCode pe Node class pehle se di hoti hai — wahan sirf Solution class paste karni hai.
import java.util.*;

class Node {
    public int val;
    public List<Node> children;
    public Node() { children = new ArrayList<>(); }
    public Node(int _val) { val = _val; children = new ArrayList<>(); }
    public Node(int _val, List<Node> _children) { val = _val; children = _children; }
}

class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            ans.add(node.val);
            for (Node child : node.children) stack.push(child);
        }
        Collections.reverse(ans); // reverse = postorder
        return ans;
    }
    public static void main(String[] args) {
        Node root = new Node(1, Arrays.asList(
            new Node(3, Arrays.asList(new Node(5), new Node(6))),
            new Node(2), new Node(4)));
        System.out.println(new Solution().postorder(root)); // [5, 6, 3, 2, 4, 1]
    }
}
