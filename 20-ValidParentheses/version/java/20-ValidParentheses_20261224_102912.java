// Last updated: 12/24/2026, 10:29:12 AM
1class Solution {
2    public boolean isValid(String s) {
3        
4        Stack<Character> st = new Stack<>();
5
6        for(char ch:s.toCharArray()){
7            if(ch=='(' || ch=='{' || ch=='['){
8                st.push(ch);
9            }
10            else{
11                if(st.isEmpty())
12                return false;
13
14                
15            char top=st.pop();
16
17        
18            if(ch==')'&& top!='(' || ch=='}'&& top!='{' || ch==']'&& top!='['){
19                return false;
20            }
21        }
22            }
23
24        return st.isEmpty();
25    }
26}