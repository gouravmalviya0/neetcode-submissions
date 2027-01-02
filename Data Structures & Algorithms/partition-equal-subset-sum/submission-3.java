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
        boolean[] prev = new boolean[target+1];


        prev[0] = true;

        if(nums[0] < target) prev[nums[0]] = true;

        for(int i = 1;i<nums.length;i++) {
            boolean[] curr = new boolean[target+1];
            curr[0] = true;
            for(int t = 1;t<=target;t++) {
                boolean take = false;
                if(t >= nums[i]) {
                    take = prev[t - nums[i]];
                }
                boolean notTake = prev[t];

                curr[t] = take || notTake;
            }
            prev = curr;
        }

        return prev[target];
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
