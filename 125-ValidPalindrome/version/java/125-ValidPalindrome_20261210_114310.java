// Last updated: 10/12/2026, 11:43:10
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase();
4        s=s.replaceAll("[^a-z0-9]","");
5        int l=0;
6        int r=s.length()-1;
7        while(l<r){
8            if(s.charAt(l)!=s.charAt(r)){
9                return false;
10            }
11            l++;
12            r--;
13        }
14        return true; 
15    }
16}