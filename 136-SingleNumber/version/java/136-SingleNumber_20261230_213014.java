// Last updated: 12/30/2026, 9:30:14 PM
1
2class Solution {
3    public int singleNumber(int[] nums) {
4        int result = 0;
5
6        for (int i = 0; i < nums.length; i++) {
7            result = result ^ nums[i];
8        }
9
10        return result;
11    }
12}
13