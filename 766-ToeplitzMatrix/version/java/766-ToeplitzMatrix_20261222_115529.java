// Last updated: 22/12/2026, 11:55:29
1class Solution {
2    public boolean isToeplitzMatrix(int[][] matrix) {
3        int m=matrix.length-1;
4        int n=matrix[0].length-1;
5        for(int i=0;i<m;i++){
6            for(int j=0;j<n;j++){
7                if(matrix[i][j]!=matrix[i+1][j+1]){
8                    return false;
9                }
10            }
11        }
12        return true;
13    }
14}