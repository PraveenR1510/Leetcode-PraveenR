// Last updated: 12/21/2026, 12:22:13 PM
1class Solution {
2    public int count(int[] nums,int k){
3        int count=0;
4        int ocount=0;
5        int j=0;
6        int i=0;
7
8        while(i<nums.length){
9            if(nums[i]%2!=0){
10                ocount++;
11            }
12            while(ocount>k){
13                if(nums[j]%2!=0){
14                    ocount--;
15                }
16                j++;
17            }
18            count += (i - j + 1);
19            i++;
20        }
21        return count;
22    }
23    public int numberOfSubarrays(int[] nums, int k) {
24        
25        return count(nums,k) - count(nums,k-1);
26
27    }
28}