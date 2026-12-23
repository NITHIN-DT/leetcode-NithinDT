// Last updated: 23/12/2026, 13:40:52
1class Solution {
2    public int longestPalindrome(String s) {
3        HashMap<Character,Integer>map=new HashMap<>();
4        for(char ch:s.toCharArray()){
5            map.put(ch,map.getOrDefault(ch,0)+1);
6        }
7        int length=0;
8        for(int c:map.values()){
9            length+=(c/2)*2;
10        }
11        if(length<s.length())
12            length++;
13        return length;
14    }
15}