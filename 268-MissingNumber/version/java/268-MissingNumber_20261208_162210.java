// Last updated: 08/12/2026, 16:22:10
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=(n*(n+1))/2;
5        int n1=0;
6        for(int i=0;i<nums.length;i++){
7            n1+=nums[i];
8        }
9        return sum-n1;
10    }
11}