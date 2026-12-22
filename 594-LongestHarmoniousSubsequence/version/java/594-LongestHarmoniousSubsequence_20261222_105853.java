// Last updated: 12/22/2026, 10:58:53 AM
1class Solution {
2    public int findLHS(int[] nums) {
3        
4        Map<Integer,Integer> map =new HashMap<>();
5
6        int res=0;
7
8        for(int i:nums){
9            map.put(i,map.getOrDefault(i,0)+1);
10        }
11
12        for(int i:map.keySet()){
13            if(map.containsKey(i+1)){
14                res=Math.max(res,map.get(i)+map.get(i+1));
15            }
16        }
17
18        return res;
19    }
20}