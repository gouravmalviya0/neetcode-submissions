class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        return getCombinationCountDp(coins.length-1, amount, coins, dp);
    }

    public int getCombinationCountDp(int index, int target, int[] nums, int[][] dp) {
        for (int i = 0; i < nums.length; i++) {
            dp[i][0] = 1;
        }

        for(int tar=0;tar<=target;tar++) {
            if(tar % nums[0] == 0) {
                dp[0][tar] = 1;
            }
        }

        for (int i = 1; i < nums.length; i++) {
            for (int t = 0; t <= target; t++) {
                int take = 0;
                if (t >= nums[i]) {
                    take = dp[i][t-nums[i]];
                }
                int notTake = dp[i-1][t];

                dp[i][t] = take + notTake;
            }
        }

        return dp[nums.length-1][target];
    }
}
