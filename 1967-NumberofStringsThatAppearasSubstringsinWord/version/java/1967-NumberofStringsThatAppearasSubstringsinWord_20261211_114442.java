// Last updated: 11/12/2026, 11:44:42
1class Solution {
2    public int numOfStrings(String[] patterns, String word) {
3        int c=0;
4        for(int i=0;i<patterns.length;i++){
5            if(word.contains(patterns[i])){
6                c++;
7            }
8        }
9        return c;
10    }
11}