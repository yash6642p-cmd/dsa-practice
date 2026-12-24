// Day 65 Problem 2: LC 556 Next Greater Element III (Medium) — Stack
// Problem (Hinglish): Digits ko rearrange karke n se bada sabse chhota number banao. Na bane ya 32-bit se bada ho to -1.
// Approach (Hinglish): Peeche se pehla digit dhoondo jo agle se chhota ho (pivot). Usse bada sabse chhota digit peeche se swap karo, phir peeche wala hissa reverse (ascending) kar do.
// Time: O(d) | Space: O(d), d = digits
// Key learning: Next permutation = pivot + swap + reverse suffix.

class Solution {
    public int nextGreaterElement(int n) {
        char[] d = String.valueOf(n).toCharArray();
        int i = d.length - 2;
        while (i >= 0 && d[i] >= d[i + 1]) i--;
        if (i < 0) return -1;
        int j = d.length - 1;
        while (d[j] <= d[i]) j--;
        char t = d[i]; d[i] = d[j]; d[j] = t;
        for (int l = i + 1, r = d.length - 1; l < r; l++, r--) {
            t = d[l]; d[l] = d[r]; d[r] = t;
        }
        long ans = Long.parseLong(new String(d));
        return ans <= Integer.MAX_VALUE ? (int) ans : -1;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.nextGreaterElement(12)); // 21
        System.out.println(s.nextGreaterElement(21)); // -1
        System.out.println(s.nextGreaterElement(230241)); // 230412
    }
}
