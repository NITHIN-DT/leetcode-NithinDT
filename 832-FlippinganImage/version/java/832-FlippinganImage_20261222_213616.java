// Last updated: 22/12/2026, 21:36:16
1class Solution {
2    public int[][] flipAndInvertImage(int[][] image) {
3        for(int row[]:image){
4            int left=0;
5            int right=row.length-1;
6            while(left<=right){
7                int temp=row[left];
8                row[left]=1-row[right];
9                row[right]=1-temp;
10                left++;
11                right--;
12            }
13        }
14        return image;
15    }
16}