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
        int[][] dp = new int[nums.length][target+1];
        for(int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        return canPartition(nums.length-1, target, nums, dp);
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
