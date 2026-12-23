class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int dp[] = new int[cost.length+1];
        //Arrays.fill(dp, -1);
        return minCost(cost, cost.length, dp);
    }

    public int minCost(int[] cost, int n, int dp[]) {
        if(n <= 1) {
            return 0;
        }
        if(dp[n] != 0) {
            return dp[n];
        }
        int left = cost[n-1] + minCost(cost, n-1, dp);
        int right = cost[n-2] + minCost(cost, n-2, dp);
        dp[n] = Math.min(left, right);
        return dp[n];
    }
}
