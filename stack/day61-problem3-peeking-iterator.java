// Day 61 Problem 3: Peeking Iterator (LC 284) - Medium
// Problem (Hinglish): Iterator diya hai (next/hasNext), uske upar
// peek() do — agla element bina consume kiye dikhao.
// Approach (Hinglish): Ek element pehle se cache (lookahead) me rakho.
// peek cache return karta hai, next cache deke agla bhar deta hai.
// Time: O(1) per operation, Space: O(1)
// Key learning: Peek = ek-step lookahead cache pattern.
// NOTE: LeetCode template class PeekingIterator hai, Solution nahi.

import java.util.*;

class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> it;
    private Integer cached;

    public PeekingIterator(Iterator<Integer> iterator) {
        it = iterator;
        cached = it.hasNext() ? it.next() : null; // pehla cache karo
    }

    public Integer peek() {
        return cached; // bina consume kiye
    }

    @Override
    public Integer next() {
        Integer val = cached;
        cached = it.hasNext() ? it.next() : null; // agla cache bharo
        return val;
    }

    @Override
    public boolean hasNext() {
        return cached != null;
    }

    public static void main(String[] args) {
        PeekingIterator p = new PeekingIterator(Arrays.asList(1,2,3).iterator());
        System.out.println(p.next());    // 1
        System.out.println(p.peek());    // 2
        System.out.println(p.next());    // 2
        System.out.println(p.next());    // 3
        System.out.println(p.hasNext()); // false
    }
}
