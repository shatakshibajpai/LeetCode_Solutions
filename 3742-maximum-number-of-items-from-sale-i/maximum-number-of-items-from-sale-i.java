class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int[] dp = new int[budget + 1];
        int min = Integer.MAX_VALUE;
        for (int[] item : items) {
            int f = item[0], p = item[1];
            min = Math.min(min, p);
            int cnt = 0;
            for (int[] x : items) {
                if (x[0] % f == 0) cnt++;
            }
            for (int j = budget; j >= p; j--) {
                dp[j] = Math.max(dp[j], dp[j - p] + cnt);
            }
        }
        int ans = 0;
        for (int i = 0; i <= budget; i++) {
            ans = Math.max(ans, dp[i] + (budget - i) / min);
        }
        return ans;
    }
}