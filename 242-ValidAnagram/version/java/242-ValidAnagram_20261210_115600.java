// Last updated: 10/12/2026, 11:56:00
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        char[] a=s.toCharArray();
4        char[] b=t.toCharArray();
5        if(s.length()!=t.length())
6        {
7            return false;
8        }
9        Arrays.sort(a);
10        Arrays.sort(b);
11        return Arrays.equals(a,b);
12    }
13}