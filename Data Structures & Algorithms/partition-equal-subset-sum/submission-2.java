class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for(int n : nums) {
            totalSum += n;
        }

        if(totalSum % 2 != 0) {
            return false;
        }
        int target = totalSum/2;
        boolean[][] dp = new boolean[nums.length][target+1];

        for(int i=0;i<nums.length;i++) {
            dp[i][0] = true;
        }

        if(nums[0] < target) dp[0][nums[0]] = true;

        for(int i = 1;i<nums.length;i++) {
            for(int t = 1;t<=target;t++) {
                boolean take = false;
                if(t >= nums[i]) {
                    take = dp[i-1][t - nums[i]];
                }
                boolean notTake = dp[i-1][t];

                dp[i][t] = take || notTake;
            }
        }

        return dp[nums.length-1][target];
    }

    public boolean canPartition(int index, int target, int[] nums, int[][] dp) {
        if(target == 0) {
            return true;
        }

        if(index == 0) {
            return nums[0] == target;
        }

        if(dp[index][target] != -1) {
            return dp[index][target] == 1 ? true : false;
        }

        boolean take = false;
        if(target >= nums[index]) {
            take = canPartition(index-1, target - nums[index], nums, dp);
        }
        boolean notTake = canPartition(index-1, target, nums, dp);

        boolean ans  = take || notTake;
        dp[index][target] = ans ? 1 : 0;
        return ans;
    }
}
