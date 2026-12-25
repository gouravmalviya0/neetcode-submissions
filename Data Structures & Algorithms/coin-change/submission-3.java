class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[amount+1][coins.length];
        for(int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        int ans = coinCombination(coins, amount, 0, coins.length, dp);
        return  ans == Integer.MAX_VALUE ? -1 : ans;
    }

     private static int coinCombination(int[] arr, int amount, int index, int length, int[][] dp) {
                if (amount == 0) {
            return 0;
        }
        if(amount < 0 || index >= length) {
            return Integer.MAX_VALUE;
        }

        if(dp[amount][index] != -1) {
            return dp[amount][index];
        }

        int min = Integer.MAX_VALUE;
        for(int i=index;i<length;i++) {
            int left = coinCombination(arr, amount-arr[i], i,  length, dp);

            if (left != Integer.MAX_VALUE) {
                min = Math.min(min, 1 + left);
            }
        }
        return dp[amount][index] = min;
    }
}
