// Last updated: 12/18/2026, 9:58:45 AM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        
4        // int sum=0;
5        // int max=0;
6
7        // for(int i=0;i<k;i++){
8        //     sum+=nums[i];
9        // }
10
11        // max=sum;
12
13        // for(int i=k;i<nums.length;i++){
14        //     sum=sum-nums[i-k];
15        //     sum=sum+nums[i];
16
17        //     max=Math.max(sum,max);
18        // }
19
20        // return max;
21        
22        // int sum=0;
23        // int max=0;
24
25        // Set<Integer> set =new HashSet<>();
26
27        // int left=0;
28
29        // for(int right=0;right<nums.length;right++){
30        //     sum+=nums[right];
31        //     set.add(nums[right]);
32
33        //     if(right-left+1>k){
34        //         sum=sum-nums[left];
35        //         set.remove(nums[left]);
36        //         left++;
37        //     }
38
39        //     if(right-left+1==k && set.size()==k){
40        //         max=Math.max(sum,max);
41        //     }
42        // }
43
44        // return max;
45
46        long sum=0;
47        long max=0;
48
49        Map<Integer,Integer> map=new HashMap<>();
50
51        int left=0;
52
53        for(int right=0;right<nums.length;right++){
54            sum+=nums[right];
55
56            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
57
58            if(right-left+1>k){
59
60                sum=sum-nums[left];
61
62                map.put(nums[left],map.get(nums[left])-1);
63
64            if(map.get(nums[left])==0){
65                map.remove(nums[left]);
66            }
67
68            left++;
69            }
70        
71
72        if(right-left+1==k && map.size()==k){
73            max=Math.max(max,sum);
74        }
75        }
76        return max;
77
78    }
79}