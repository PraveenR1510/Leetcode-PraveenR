// Last updated: 12/22/2026, 10:20:59 AM
1class Solution {
2    public boolean containsNearbyDuplicate(int[] nums, int k) {
3        
4        Map<Integer,Integer> map = new HashMap<>();
5        
6        for(int i=0;i<nums.length;i++){
7
8            int val=nums[i];
9
10            if(map.containsKey(val)){
11                int j=map.get(val);
12                if(i-j<=k){
13                    return true;
14                }
15            }
16
17            map.put(val,i);
18        }
19
20        return false;
21
22    }
23}