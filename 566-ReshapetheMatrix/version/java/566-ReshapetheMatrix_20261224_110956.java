// Last updated: 24/12/2026, 11:09:56
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int m=mat.length;
4        int n=mat[0].length;
5        if(m*n!=r*c){
6            return mat;
7        }
8        int res[][]=new int[r][c];
9        int k=0;
10        for(int i=0;i<m;i++){
11            for(int j=0;j<n;j++){
12                res[k/c][k%c]=mat[i][j];
13                k++;
14            }
15        }
16        return res;
17    }
18}