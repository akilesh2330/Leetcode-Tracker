// Last updated: 12/7/2026, 2:15:44 PM
1class Solution {
2    public int numTrees(int n) {
3        int[] dp = new int[n + 1];
4        dp[0] = 1;
5        dp[1] = 1;
6        for (int i = 2; i <= n; i++) {
7            for (int j = 1; j <= i; j++) {
8                dp[i] += dp[j - 1] * dp[i - j];
9            }
10        }
11        return dp[n];
12    }
13}