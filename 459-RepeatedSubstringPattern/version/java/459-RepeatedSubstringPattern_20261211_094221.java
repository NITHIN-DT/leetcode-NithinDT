// Last updated: 11/12/2026, 09:42:21
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        String str=s+s;
4        String temp=str.substring(1,str.length()-1);
5        return temp.contains(s);
6    }
7}