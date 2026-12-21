// Last updated: 12/21/2026, 11:44:49 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        
4        int sum=0;
5        int max=0;
6
7        for(int i=0;i<k;i++){
8            sum+=nums[i];
9        }
10
11        max=sum;
12
13        for(int i=k;i<nums.length;i++){
14            sum=sum-nums[i-k];
15            sum=sum+nums[i];
16
17            max=Math.max(sum,max);
18        }
19
20        return (double)max/k;
21    }
22}