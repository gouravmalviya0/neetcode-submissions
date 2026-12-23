class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length+1];
        return adjacentSum(nums, nums.length-1, dp);
    }

    public int adjacentSum(int[] nums, int index, int[] dp) {
        if(index == 0) {
            return nums[0];
        }

        if(index < 0) {
            return 0;
        }

        if(dp[index] != 0) {
            return dp[index];
        }

        int fs = nums[index] + adjacentSum(nums, index-2, dp);
        int rs = adjacentSum(nums, index-1, dp);

        dp[index] = Math.max(fs,rs);
        return dp[index];
    }
}
