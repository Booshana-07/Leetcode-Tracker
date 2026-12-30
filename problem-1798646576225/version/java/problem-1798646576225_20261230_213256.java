// Last updated: 12/30/2026, 9:32:56 PM
1
2import java.util.*;
3
4class Solution {
5    public int subarraySum(int[] nums, int k) {
6
7        HashMap<Integer, Integer> map = new HashMap<>();
8
9        map.put(0, 1);
10
11        int sum = 0;
12        int count = 0;
13
14        for (int num : nums) {
15
16            sum += num;
17
18            if (map.containsKey(sum - k)) {
19                count += map.get(sum - k);
20            }
21
22            map.put(sum, map.getOrDefault(sum, 0) + 1);
23        }
24
25        return count;
26    }
27}
28