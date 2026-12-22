// LC 3170 Lexicographically Minimum String After Removing Stars - Medium
// Approach: 26 stack index ke, * pe sabse chhote letter ka rightmost delete.
// Time O(26n), Space O(n).
import java.util.*;
class Solution{
 public String clearStars(String s){
  List<Deque<Integer>> st=new ArrayList<>();
  for(int i=0;i<26;i++) st.add(new ArrayDeque<>());
  boolean[] rem=new boolean[s.length()];
  for(int i=0;i<s.length();i++){
   char ch=s.charAt(i);
   if(ch=='*'){rem[i]=true;for(int j=0;j<26;j++) if(!st.get(j).isEmpty()){rem[st.get(j).pop()]=true;break;}}
   else st.get(ch-'a').push(i);
  }
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<s.length();i++) if(!rem[i]) sb.append(s.charAt(i));
  return sb.toString();
 }
}
