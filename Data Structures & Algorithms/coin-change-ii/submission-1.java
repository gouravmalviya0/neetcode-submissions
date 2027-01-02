class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];

        for(int[] n : dp) {
            Arrays.fill(n, -1);
        }
        return getCombinationCountDp(coins.length-1, amount, coins, dp);
    }

    public int getCombinationCountDp(int index, int target, int[] nums, int[][] dp) {
        if(target == 0) {
            return 1;
        }

        if(target < 0 || index < 0) {
            return 0;
        }

        if(index == 0) {
            return target % nums[0] == 0 ? 1 : 0;
        }

        if (dp[index][target] != -1) {
            return dp[index][target];
        }
        int take = 0;
        if (target >= nums[index]) {
            take = getCombinationCountDp(index, target-nums[index], nums, dp);
        }
        int notTake = getCombinationCountDp(index-1, target, nums, dp);

        return dp[index][target] = take + notTake;
    }
}
