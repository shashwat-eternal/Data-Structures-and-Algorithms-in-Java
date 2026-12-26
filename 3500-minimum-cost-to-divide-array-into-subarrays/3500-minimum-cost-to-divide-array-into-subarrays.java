class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long sumCost = preCost[j + 1] - preCost[i];

                long current = (preNums[j + 1] + k) * sumCost
                        + (long) k * (preCost[n] - preCost[j + 1])
                        + dp[j + 1];

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[0];
    }
}