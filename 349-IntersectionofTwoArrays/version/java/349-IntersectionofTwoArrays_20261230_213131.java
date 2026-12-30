// Last updated: 12/30/2026, 9:31:31 PM
1
2import java.util.*;
3
4class Solution {
5    public int[] intersection(int[] nums1, int[] nums2) {
6
7        HashSet<Integer> set = new HashSet<>();
8
9        for (int num : nums1) {
10            set.add(num);
11        }
12
13        HashSet<Integer> result = new HashSet<>();
14
15        for (int num : nums2) {
16            if (set.contains(num)) {
17                result.add(num);
18            }
19        }
20
21        int[] ans = new int[result.size()];
22        int i = 0;
23
24        for (int num : result) {
25            ans[i++] = num;
26        }
27
28        return ans;
29    }
30}
31