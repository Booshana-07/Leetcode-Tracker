// Last updated: 12/28/2026, 11:56:38 AM
1class Solution {
2    public int arraySign(int[] nums) {
3        int pro = 1;
4        for(int i : nums){
5            if(i == 0)return 0;
6            if(i < 0){
7                pro *= -1;
8            }
9        }
10        return (pro > 0)? 1:-1;
11    }
12}