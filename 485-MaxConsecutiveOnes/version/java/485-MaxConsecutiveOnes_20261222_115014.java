// Last updated: 22/12/2026, 11:50:14
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1){
7                c++;
8            if(c>max)
9                max=c;
10            }
11            else{
12                c=0;
13            }
14        }
15        return max;
16    }
17}