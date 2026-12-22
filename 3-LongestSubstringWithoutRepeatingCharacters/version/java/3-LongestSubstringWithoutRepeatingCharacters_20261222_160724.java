// Last updated: 12/22/2026, 4:07:24 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3
4      Set<Character> set = new HashSet<>();
5
6      int left=0;
7      int max=0;
8
9      for(int right=0;right<s.length();right++){
10
11        char c=s.charAt(right);
12
13        while(set.contains(c)){
14
15          set.remove(s.charAt(left));
16          left++;
17        }
18
19        set.add(c);
20
21        max=Math.max(max,right-left+1);
22      }
23      return max;
24    }
25}