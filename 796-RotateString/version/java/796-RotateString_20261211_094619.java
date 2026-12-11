// Last updated: 11/12/2026, 09:46:19
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if(s.length()!=goal.length()){
4            return false;
5        }
6        String str=s+s;
7        return str.contains(goal);
8    }
9}