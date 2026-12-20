// Day 61 Problem 5: Car Fleet II (LC 1776) - Hard (stretch)
// Problem (Hinglish): Cars ki position/speed di hai. Tez car aage wali
// ko pakde to fleet ban jata hai. Har car ka collision time batao,
// kabhi nahi to -1.
// Approach (Hinglish): Right se left monotonic stack. Stack top ki
// speed current se zyada/equal ho to pop (kabhi nahi pakdegi).
// Warna catch time t = (topPos-pos)/(speed-topSpeed); agar t >= top
// ka apna collision time, top pehle ghul jayegi, pop karke aage dekho.
// Time: O(n), Space: O(n)
// Key learning: Monotonic stack + pehle-ghulne-wale ko skip karna.

import java.util.*;

class Solution {
    public double[] getCollisionTimes(int[][] cars) {
        int n = cars.length;
        double[] ans = new double[n];
        Arrays.fill(ans, -1.0);
        Deque<double[]> stack = new ArrayDeque<>(); // pos, speed, time
        for (int i = n - 1; i >= 0; i--) {
            double pos = cars[i][0], speed = cars[i][1];
            while (!stack.isEmpty()) {
                double[] top = stack.peek();
                if (speed <= top[1]) { stack.pop(); continue; }
                double t = (top[0] - pos) / (speed - top[1]);
                if (top[2] != -1 && t >= top[2]) { stack.pop(); continue; }
                ans[i] = t;
                break;
            }
            stack.push(new double[]{pos, speed, ans[i]});
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(Arrays.toString(
            s.getCollisionTimes(new int[][]{{1,2},{2,1},{4,3},{7,2}})));
        // [1.0, -1.0, 3.0, -1.0]
        System.out.println(Arrays.toString(
            s.getCollisionTimes(new int[][]{{3,4},{5,4},{6,3},{9,1}})));
        // [2.0, 1.0, 1.5, -1.0]
    }
}
