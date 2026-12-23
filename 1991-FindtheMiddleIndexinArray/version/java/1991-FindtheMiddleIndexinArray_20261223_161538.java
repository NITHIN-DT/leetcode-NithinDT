// Last updated: 23/12/2026, 16:15:38
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int tsum=0;
4        int lsum=0;
5        for(int i=0;i<nums.length;i++){
6            tsum+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int rsum=tsum-lsum-nums[i];
10            if(rsum==lsum){
11                return i;
12            }
13            lsum+=nums[i];
14        }
15        return -1;
16    }
17}