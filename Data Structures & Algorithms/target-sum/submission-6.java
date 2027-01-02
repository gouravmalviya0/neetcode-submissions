class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int i=0;i<nums.length;i++) {
            totalSum+=nums[i];
        }

        if(totalSum - target < 0 || (totalSum-target)%2 != 0) return 0;

        int newTarget = (totalSum - target) / 2;
        int[][] dp = new int[nums.length][newTarget + 1];
        for (int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        return findWays(nums.length-1, newTarget, nums, dp);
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
}
