// Last updated: 23/12/2026, 15:57:33
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int tot=0;
4        int lsum=0;
5        for(int i=0;i<nums.length;i++){
6            tot+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int rsum=tot-lsum-nums[i];
10            if(rsum==lsum){
11                return i;
12            }
13            lsum+=nums[i];
14        }
15        return -1;
16    }
17}