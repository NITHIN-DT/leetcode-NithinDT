// Last updated: 14/12/2026, 14:51:30
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3        int s=0;
4        int prefixsum[]=new int[nums.length+1];
5        for(int i=1;i<nums.length+1;i++){
6            prefixsum[i]=prefixsum[i-1]+nums[i-1];
7        }
8        for(int i=0;i<prefixsum.length;i++){
9            for(int j=i+1;j<prefixsum.length;j++){
10                if(prefixsum[j]-prefixsum[i]==k)
11                    s++;
12            }
13        }
14        return s;
15
16        // int count=0;
17        // for(int i=0;i<nums.length;i++){
18        //     int sum=0;
19        //     for(int j=i;j<nums.length;j++){
20        //         sum+=nums[j];
21        //         if(sum==k){
22        //             count++;
23        //         }
24        //     }
25        // }
26        // return count;
27    }
28}