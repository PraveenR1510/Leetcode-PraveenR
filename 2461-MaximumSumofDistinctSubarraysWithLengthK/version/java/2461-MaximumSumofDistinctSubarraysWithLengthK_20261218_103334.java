// Last updated: 12/18/2026, 10:33:34 AM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        
4        long sum=0;
5        long max=0;
6
7        Map<Integer,Integer> map=new HashMap<>();
8
9        int left=0;
10
11        for(int i=0;i<nums.length;i++){
12            sum+=nums[i];
13
14            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
15
16            if(i-left+1>k){
17                sum=sum-nums[left];
18
19                map.put(nums[left],map.get(nums[left])-1);
20
21            if(map.get(nums[left])==0){
22                map.remove(nums[left]);
23            }
24            left++;
25        }
26            if(i-left+1==k && map.size()==k){
27            max=Math.max(max,sum);
28        }
29
30        }
31        return max;
32    }
33}