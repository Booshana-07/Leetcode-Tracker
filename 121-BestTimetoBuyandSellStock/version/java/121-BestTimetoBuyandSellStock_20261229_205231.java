// Last updated: 12/29/2026, 8:52:31 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minPrice = Integer.MAX_VALUE;
4        int maxProfit = 0;
5
6        for (int i = 0; i < prices.length; i++) {
7            if (prices[i] < minPrice) {
8                minPrice = prices[i];
9            } else {
10                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
11            }
12        }
13
14        return maxProfit;
15    }
16}