// Day 61 Problem 2: Product of the Last K Numbers (LC 1352) - Medium
// Problem (Hinglish): Stream me numbers add hote hain, getProduct(k) =
// last k numbers ka product, dono O(1) me.
// Approach (Hinglish): Prefix products list, shuruaat [1]. Zero aaye to
// reset [1], warna last*num append. getProduct: k >= size to 0, warna
// last / prefix[size-1-k].
// Time: O(1) per operation, Space: O(n)
// Key learning: Prefix-product trick; zero pe reset karna hi key hai.
// NOTE: LeetCode template class ProductOfNumbers hai, Solution nahi.

import java.util.*;

class ProductOfNumbers {
    private List<Integer> prefix = new ArrayList<>(Arrays.asList(1));

    public void add(int num) {
        if (num == 0) {
            prefix = new ArrayList<>(Arrays.asList(1)); // zero pe reset
        } else {
            prefix.add(prefix.get(prefix.size() - 1) * num);
        }
    }

    public int getProduct(int k) {
        if (k >= prefix.size()) return 0; // window me zero hai
        return prefix.get(prefix.size() - 1) / prefix.get(prefix.size() - 1 - k);
    }

    public static void main(String[] args) {
        ProductOfNumbers p = new ProductOfNumbers();
        for (int x : new int[]{3,0,2,5,4}) p.add(x);
        System.out.println(p.getProduct(2)); // 20
        System.out.println(p.getProduct(3)); // 40
        System.out.println(p.getProduct(4)); // 0
        p.add(8);
        System.out.println(p.getProduct(2)); // 32
    }
}
