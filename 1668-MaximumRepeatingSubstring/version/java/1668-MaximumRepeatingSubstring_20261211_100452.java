// Last updated: 11/12/2026, 10:04:52
1class Solution {
2    public int maxRepeating(String sequence, String word) {
3        int c=0;
4        String temp=word;
5        while(sequence.contains(temp)){
6            c++;
7            temp+=word;
8        }
9        return c;
10    }
11}