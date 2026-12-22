// Last updated: 12/22/2026, 2:36:46 PM
1class Solution {
2    public int longestOnes(int[] nums, int k) {
3        
4        int left=0;
5        int zeros=0;
6        int max=0;
7
8        for(int right=0;right<nums.length;right++){
9
10            if(nums[right]==0){
11                zeros++;
12            }
13
14            while(zeros>k){
15                if(nums[left]==0){
16                    zeros--;
17                }
18                left++;
19            }
20
21          max=Math.max(max,right-left+1);
22        }
23        return max;
24    }
25}