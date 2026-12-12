// Last updated: 12/12/2026, 10:32:09
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        HashMap<Integer,Integer> map=new HashMap<>();
4        for(int i:nums){
5            map.put(i,map.getOrDefault(i,0)+1);
6        }
7        int s=0;
8        for(int i:nums){
9            if(map.get(i)==1){
10                s+=i;
11            }
12        }
13        return s;
14    }
15}