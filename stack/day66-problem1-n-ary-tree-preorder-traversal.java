// Day 66 Problem 1: LC 589 N-ary Tree Preorder Traversal (Easy) — Stack
// Problem (Hinglish): N-ary tree ke nodes ko preorder me do — pehle node, phir children left-to-right.
// Approach (Hinglish): Stack me root push karo, pop karke answer me daalo, children REVERSE order me push karo taaki left child pehle pop ho.
// Time: O(n) | Space: O(n)
// Key learning: Stack LIFO hai, isliye children ulta push = sahi order.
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
    public List<Integer> preorder(Node root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            ans.add(node.val);
            // children reverse push karo
            for (int i = node.children.size() - 1; i >= 0; i--) {
                stack.push(node.children.get(i));
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Node root = new Node(1, Arrays.asList(
            new Node(3, Arrays.asList(new Node(5), new Node(6))),
            new Node(2), new Node(4)));
        System.out.println(new Solution().preorder(root)); // [1, 3, 5, 6, 2, 4]
    }
}
