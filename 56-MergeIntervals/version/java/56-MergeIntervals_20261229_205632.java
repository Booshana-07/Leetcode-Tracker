// Last updated: 12/29/2026, 8:56:32 PM
1import java.util.*;
2
3class Solution {
4    public int[][] merge(int[][] intervals) {
5        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
6
7        List<int[]> result = new ArrayList<>();
8
9        for (int[] interval : intervals) {
10
11            if (result.isEmpty() ||
12                result.get(result.size() - 1)[1] < interval[0]) {
13
14                result.add(interval);
15
16            } else {
17                result.get(result.size() - 1)[1] =
18                    Math.max(result.get(result.size() - 1)[1],
19                             interval[1]);
20            }
21        }
22
23        return result.toArray(new int[result.size()][]);
24    }
25}