// Last updated: 12/31/2026, 1:49:58 PM
1
2import java.util.*;
3
4class Solution {
5    public List<Integer> findAnagrams(String s, String p) {
6
7        List<Integer> result = new ArrayList<>();
8
9        int[] sCount = new int[26];
10        int[] pCount = new int[26];
11
12        int n = s.length();
13        int m = p.length();
14
15        if (m > n) return result;
16
17        for (int i = 0; i < m; i++) {
18            sCount[s.charAt(i) - 'a']++;
19            pCount[p.charAt(i) - 'a']++;
20        }
21
22        if (Arrays.equals(sCount, pCount)) {
23            result.add(0);
24        }
25
26        for (int i = m; i < n; i++) {
27
28            // Add new character
29            sCount[s.charAt(i) - 'a']++;
30
31            // Remove old character
32            sCount[s.charAt(i - m) - 'a']--;
33
34            if (Arrays.equals(sCount, pCount)) {
35                result.add(i - m + 1);
36            }
37        }
38
39        return result;
40    }
41}
42