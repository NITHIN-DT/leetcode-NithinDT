// Last updated: 08/12/2026, 22:08:04
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int index=0;
4        for(int i=0;i<nums.length;i++){
5            if(val!=nums[i]){
6                nums[index]=nums[i];
7                index++;
8            }
9            
10        }
11        return index;
12    }
13}