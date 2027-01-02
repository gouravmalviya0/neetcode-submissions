class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int i=0;i<nums.length;i++) {
            totalSum+=nums[i];
        }

        if(totalSum - target < 0 || (totalSum-target)%2 != 0) return 0;

        int newTarget = (totalSum - target) / 2;
        // int[][] dp = new int[nums.length][newTarget + 1];
        // for (int[] arr : dp) {
        //     Arrays.fill(arr, -1);
        // }
        // return findWays(nums.length-1, newTarget, nums, dp);

        return findWaysTabulationOptimized(newTarget, nums);
    }

    private static int findWays(int index, int target, int[] nums, int[][] dp) {
        if(index == 0) {
            if (nums[0] == 0 && target == 0) {
                return 2;
            } else if (target == 0 || nums[0] == target) {
                return 1;
            } else {
                return 0;
            }
        }

        if (dp[index][target] != -1) {
            return dp[index][target];
        }

        int notTake = findWays(index-1, target, nums, dp);
        int take = 0;
        if(target >= nums[index]) {
            take = findWays(index-1, target - nums[index], nums, dp);
        }

        return dp[index][target] = take+notTake;
    }

        private static int findWaysTabulation(int target, int[] nums) {
        int[][] dp = new int[nums.length][target + 1];
        for (int i = 0; i < nums.length; i++) {
            dp[i][0] = 2;
        }
        if (nums[0] != 0) {
            dp[0][0] = 1;
            if(nums[0] <= target)
            dp[0][nums[0]] = 1;
        }

        for (int i = 1; i < nums.length; i++) {
            for (int t = 0; t <= target; t++) {
                int notTake = dp[i - 1][t];
                int take = 0;
                if (t >= nums[i]) {
                    take = dp[i - 1][t - nums[i]];
                }
                dp[i][t] = take + notTake;
            }
        }

        return dp[nums.length - 1][target];
    }

        private static int findWaysTabulationOptimized(int target, int[] nums) {
        int[] prev = new int[target + 1];
        prev[0] = 2;
        if (nums[0] != 0) {
            prev[0] = 1;
            if(nums[0] <= target) {
                prev[nums[0]] = 1;
            }
        }


        for (int i = 1; i < nums.length; i++) {
            int[] curr = new int[target+1];
            curr[0] = prev[0];
            for (int t = 0; t <= target; t++) {
                int notTake = prev[t];
                int take = 0;
                if (t >= nums[i]) {
                    take = prev[t - nums[i]];
                }
                curr[t] = take + notTake;
            }
            prev = curr;
        }


        return prev[target];
    }
}
