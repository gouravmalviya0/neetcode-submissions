class Solution {
    public int rob(int[] nums) {
        //int[] dp = new int[nums.length+1];
        return adjacentSum(nums);
    }

    public int adjacentSum(int[] nums) {
         int prev = nums[0];
        int prev2 = 0;
        for(int i= 1;i<nums.length;i++) {
            int take = nums[i];
            if(i-2 >= 0) {
                take+= prev2;
            }
            int notTake = prev;

            int curr = Math.max(take, notTake);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}
