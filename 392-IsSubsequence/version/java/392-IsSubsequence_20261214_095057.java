// Last updated: 14/12/2026, 09:50:57
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3      int i=0;
4      for(int j=0;j<t.length()&&i<s.length();j++){
5        if(s.charAt(i)==t.charAt(j))
6            i++;
7      }
8      return i==s.length();
9    }
10}