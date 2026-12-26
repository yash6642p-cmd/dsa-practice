// Day 67 Problem 4: Flatten a Multilevel Doubly Linked List (LC 430) - Medium
// Problem (Hinglish): Child lists ko node ke turant baad jod ke ek doubly list banao, child null karo.
// Approach (Hinglish): Stack pe purana next park karo, child ko next banao, prev fix karo; list khatam ho to stack se next jodo.
// Time: O(n) | Space: O(n) worst
// Key learning: Next park karo, child pehle.
// NOTE: LeetCode pe sirf Solution class paste karni hai, Node wahi deta hai.
import java.util.*;

class Node {
    int val; Node prev, next, child;
    Node(int v) { val = v; }
}

class Solution {
    public Node flatten(Node head) {
        if (head == null) return null;
        Deque<Node> stack = new ArrayDeque<>();
        Node cur = head;
        while (cur != null) {
            if (cur.child != null) {
                if (cur.next != null) stack.push(cur.next);
                cur.next = cur.child;
                cur.child.prev = cur;
                cur.child = null;
            }
            if (cur.next == null && !stack.isEmpty()) {
                Node nxt = stack.pop();
                cur.next = nxt;
                nxt.prev = cur;
            }
            cur = cur.next;
        }
        return head;
    }
}

class Main {
    public static void main(String[] args) {
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3);
        Node n7 = new Node(7), n8 = new Node(8), n11 = new Node(11), n12 = new Node(12);
        n1.next = n2; n2.prev = n1; n2.next = n3; n3.prev = n2;
        n7.next = n8; n8.prev = n7; n11.next = n12; n12.prev = n11;
        n3.child = n7; n8.child = n11;
        Node head = new Solution().flatten(n1);
        for (Node c = head; c != null; c = c.next) System.out.print(c.val + " ");
        System.out.println(); // 1 2 3 7 8 11 12
    }
}
