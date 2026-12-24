// Last updated: 24/12/2026, 11:01:13
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] ans = new int[n];
5
6        int prefix = 1;
7
8        for (int i = 0; i < n; i++) {
9            ans[i] = prefix;
10            prefix *= nums[i];
11        }
12
13        int suffix = 1;
14
15        for (int i = n - 1; i >= 0; i--) {
16            ans[i] *= suffix;
17            suffix *= nums[i];
18        }
19
20        return ans;
21    }
22}