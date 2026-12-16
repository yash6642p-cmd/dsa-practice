// LC 1944 Number of Visible People in a Queue - Hard (stretch)
// Problem (Hinglish): Har person ke right me kitne log dikhte hain; lamba person view block karta hai.
// Approach: Right se left monotonic decreasing stack - chhote pop + count, bacha lamba blocker +1.
// Time: O(n), Space: O(n)
// Key learning: Visible chain = decreasing heights + ek taller blocker.
import java.util.*;

class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int[] ans = new int[heights.length];
        Deque<Integer> stack = new ArrayDeque<>(); // decreasing heights
        for (int i = heights.length - 1; i >= 0; i--) {
            int count = 0;
            while (!stack.isEmpty() && stack.peek() < heights[i]) {
                stack.pop(); // chhota person dikhta hai
                count++;
            }
            if (!stack.isEmpty()) count++; // pehla lamba blocker bhi dikhta hai
            ans[i] = count;
            stack.push(heights[i]);
        }
        return ans;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.canSeePersonsCount(new int[]{10, 6, 8, 5, 11, 9}))); // [3, 1, 2, 1, 1, 0]
        System.out.println(Arrays.toString(sol.canSeePersonsCount(new int[]{5, 1, 2, 3, 10})));      // [4, 1, 1, 1, 0]
        System.out.println(Arrays.toString(sol.canSeePersonsCount(new int[]{1})));                   // [0]
    }
}
