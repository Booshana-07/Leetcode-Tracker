// Last updated: 12/28/2026, 4:03:07 PM
1
2class Solution {
3    public void rotate(int[] nums, int k) {
4        int n = nums.length;
5        k = k % n;
6        reverse(nums, 0, n - 1);
7        reverse(nums, 0, k - 1);
8        reverse(nums, k, n - 1);
9    }
10    void reverse(int[] nums, int start, int end) {
11        while (start < end) {
12            int temp = nums[start];
13            nums[start] = nums[end];
14            nums[end] = temp;
15            start++;
16            end--;
17        }
18    }
19}
20