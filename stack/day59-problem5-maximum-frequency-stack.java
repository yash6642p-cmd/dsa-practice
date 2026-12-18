// Day 59 Problem 5: Maximum Frequency Stack (LC 895) - Hard (stretch)
// Problem (Hinglish): Pop sabse zyada frequency wala element de; tie me sabse recent wala.
// Approach (Hinglish): freq map + har frequency level ka alag stack; pop maxFreq wale stack ke top se.
// Time: O(1) per push/pop, Space: O(n)
// Key learning: Frequency layers me todne se max-freq + recent dono O(1) me milte hain.
// NOTE: LeetCode template class FreqStack hai, Solution nahi - sirf FreqStack class paste karni hai.
import java.util.*;
class FreqStack {
    private Map<Integer,Integer> freq=new HashMap<>();
    private Map<Integer,Deque<Integer>> group=new HashMap<>();
    private int maxFreq=0;
    public FreqStack() {}
    public void push(int val) {
        int f=freq.getOrDefault(val,0)+1;
        freq.put(val,f);
        group.computeIfAbsent(f,k->new ArrayDeque<>()).push(val);
        maxFreq=Math.max(maxFreq,f);
    }
    public int pop() {
        int val=group.get(maxFreq).pop();
        freq.put(val,freq.get(val)-1);
        if(group.get(maxFreq).isEmpty()) maxFreq--;
        return val;
    }
    public static void main(String[] args){
        FreqStack fs=new FreqStack();
        for(int v: new int[]{5,7,5,7,4,5}) fs.push(v);
        System.out.println(fs.pop()); // 5
        System.out.println(fs.pop()); // 7
        System.out.println(fs.pop()); // 5
        System.out.println(fs.pop()); // 4
    }
}
