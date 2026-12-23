// Last updated: 12/23/2026, 2:50:13 PM
1class Solution {
2    public int longestPalindrome(String s) {
3        
4        int res=0;
5
6        Map<Character,Integer> map = new HashMap<>();
7
8        for(char ch:s.toCharArray()){
9            map.put(ch,map.getOrDefault(ch,0)+1);
10        }
11
12        for(int i:map.values()){
13           res+=(i/2)*2;
14           
15        }
16        if(res<s.length()){
17            res++;
18           }
19        
20        return res;
21    }
22}