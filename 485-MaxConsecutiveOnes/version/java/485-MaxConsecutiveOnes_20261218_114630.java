// Last updated: 12/18/2026, 11:46:30 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int n = nums.length;
4        int c = 0;
5        int max = Integer.MIN_VALUE;
6        for(int i=0;i<n;i++)
7        {
8            if(nums[i] == 1)
9            {
10                c++;
11            }
12            else
13            {
14                c=0;
15            }
16            max = Math.max(max,c);
17
18        }
19        return max;
20    }
21}