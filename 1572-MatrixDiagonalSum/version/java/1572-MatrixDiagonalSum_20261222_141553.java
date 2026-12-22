// Last updated: 22/12/2026, 14:15:53
1class Solution {
2    public int diagonalSum(int[][] mat) {
3        int n=mat.length;
4        int s=0;
5        for(int i=0;i<n;i++){
6            s+=mat[i][i];
7            if(i!=n-1-i){
8                s+=mat[i][n-1-i];
9            }
10        }
11        return s;
12    }
13}