// Last updated: 12/29/2026, 9:57:01 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        if(nums.length == 0){
4            return 0;
5        }
6        int k = 1;
7        for(int i = 1; i < nums.length; i++){
8            if(nums[i] != nums[k-1]){
9                nums[k] = nums[i];
10                k++;
11            }
12        }
13        return k;
14    }
15}