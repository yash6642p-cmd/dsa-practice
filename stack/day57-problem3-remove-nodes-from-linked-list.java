// LC 2487 Remove Nodes From Linked List - Medium
// Problem (Hinglish): Wo node hatao jiske right me usse bada value wala node hai.
// Approach: Monotonic decreasing stack - naya bada node aaye to chhote pop, phir relink.
// Time: O(n), Space: O(n)
// Key learning: "Right me bada hai kya" = monotonic decreasing stack.
// NOTE: LeetCode pe sirf Solution class paste karna; ListNode wahan pehle se hai.
import java.util.*;

class ListNode {
    int val; ListNode next;
    ListNode(int val) { this.val = val; }
}

class Solution {
    public ListNode removeNodes(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode curr = head;
        while (curr != null) {
            ListNode nxt = curr.next;
            curr.next = null;
            while (!stack.isEmpty() && stack.peek().val < curr.val) {
                stack.pop(); // chhote node ke right me bada mil gaya
            }
            stack.push(curr);
            curr = nxt;
        }
        List<ListNode> nodes = new ArrayList<>(stack); // stack ulta order dega
        Collections.reverse(nodes);
        for (int i = 0; i + 1 < nodes.size(); i++) nodes.get(i).next = nodes.get(i + 1);
        return nodes.isEmpty() ? null : nodes.get(0);
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        ListNode head = new ListNode(5);
        head.next = new ListNode(2);
        head.next.next = new ListNode(13);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(8);
        ListNode node = sol.removeNodes(head);
        while (node != null) { System.out.print(node.val + " "); node = node.next; }
        System.out.println(); // 13 8
    }
}
