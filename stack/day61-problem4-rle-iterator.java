// Day 61 Problem 4: RLE Iterator (LC 900) - Medium
// Problem (Hinglish): Encoding [count, value, ...] pairs me hai.
// next(n) agle n elements consume karke last element return karta hai,
// elements kam pad jayein to -1.
// Approach (Hinglish): Pointer i encoding pe rakho. n > current count
// ho to poora run skip karo. Phir count me se n ghata ke value do.
// Time: O(runs) total amortized, Space: O(1) extra
// Key learning: Compressed data expand mat karo, pointer chalao.
// NOTE: LeetCode template class RLEIterator hai, Solution nahi.

class RLEIterator {
    private int[] enc;
    private int i = 0; // current run ka count index

    public RLEIterator(int[] encoding) {
        enc = encoding;
    }

    public int next(int n) {
        while (i < enc.length && n > enc[i]) {
            n -= enc[i]; // poora run skip
            i += 2;
        }
        if (i >= enc.length) return -1; // elements khatm
        enc[i] -= n; // current run se n consume
        return enc[i + 1];
    }

    public static void main(String[] args) {
        RLEIterator r = new RLEIterator(new int[]{3,8,0,9,2,5});
        System.out.println(r.next(2)); // 8
        System.out.println(r.next(1)); // 8
        System.out.println(r.next(1)); // 5
        System.out.println(r.next(2)); // -1
    }
}
