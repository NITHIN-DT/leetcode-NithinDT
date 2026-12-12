// Last updated: 12/12/2026, 10:04:07
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        HashMap<Integer,Integer> map=new HashMap<>();
4        for(int i:arr){
5            map.put(i,map.getOrDefault(i,0)+1);
6        }
7        HashSet<Integer> set=new HashSet<>();
8        for(int c:map.values()){
9            if(set.contains(c)){
10                return false;
11            }
12            set.add(c);
13        }
14        return true;
15    }
16}