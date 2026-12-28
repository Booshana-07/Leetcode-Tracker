// Last updated: 12/28/2026, 2:51:18 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max = 0;
4        int len = nums.length;
5        for(int i = 0; i < len; i++){
6            for(int j = i+1; j<len; j++){
7                max = Math.max((nums[i] - 1) * (nums[j] - 1),max);
8            }
9        }
10        return max;
11    }
12}