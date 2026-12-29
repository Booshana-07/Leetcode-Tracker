// Last updated: 12/29/2026, 8:57:31 PM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3
4        if (nums1.length > nums2.length) {
5            return findMedianSortedArrays(nums2, nums1);
6        }
7
8        int m = nums1.length;
9        int n = nums2.length;
10
11        int low = 0;
12        int high = m;
13
14        while (low <= high) {
15
16            int partitionX = (low + high) / 2;
17            int partitionY = (m + n + 1) / 2 - partitionX;
18
19            int maxLeftX = (partitionX == 0)
20                ? Integer.MIN_VALUE : nums1[partitionX - 1];
21
22            int minRightX = (partitionX == m)
23                ? Integer.MAX_VALUE : nums1[partitionX];
24
25            int maxLeftY = (partitionY == 0)
26                ? Integer.MIN_VALUE : nums2[partitionY - 1];
27
28            int minRightY = (partitionY == n)
29                ? Integer.MAX_VALUE : nums2[partitionY];
30
31            if (maxLeftX <= minRightY &&
32                maxLeftY <= minRightX) {
33
34                if ((m + n) % 2 == 0) {
35                    return ((double) Math.max(maxLeftX, maxLeftY)
36                          + Math.min(minRightX, minRightY)) / 2;
37                } else {
38                    return Math.max(maxLeftX, maxLeftY);
39                }
40
41            } else if (maxLeftX > minRightY) {
42                high = partitionX - 1;
43            } else {
44                low = partitionX + 1;
45            }
46        }
47
48        return 0.0;
49    }
50}