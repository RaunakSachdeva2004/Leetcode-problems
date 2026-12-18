class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n];
        long[] prefCost = new long[n];

        prefNums[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNums[i] = prefNums[i - 1] + nums[i];
            prefCost[i] = prefCost[i - 1] + cost[i];
        }

        long totalCost = prefCost[n - 1];
        long[] dp = new long[n];

        for (int i = 0; i < n; i++) {
            long best = Long.MAX_VALUE;
            for (int j = 0; j <= i; j++) {
                long prevDp = (j == 0) ? 0L : dp[j - 1];
                long prevPrefCost = (j == 0) ? 0L : prefCost[j - 1];
                long subCost = prefCost[i] - prevPrefCost;
                long penalty = (long) k * (totalCost - prevPrefCost);

                best = Math.min(best, prevDp + prefNums[i] * subCost + penalty);
            }
            dp[i] = best;
        }

        return dp[n - 1];
    }
}