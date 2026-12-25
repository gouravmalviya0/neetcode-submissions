class Solution {
    public int coinChange(int[] coins, int amount) {
        int ans = coinCombination(coins, amount, 0, 0, coins.length);
        return  ans == Integer.MAX_VALUE ? -1 : ans;
    }

     private static int coinCombination(int[] arr, int amount, int index, int count, int length) {
        if (amount == 0) {
            return count;
        }
        if(amount < 0 || index >= length) {
            return Integer.MAX_VALUE;
        }

        int min = Integer.MAX_VALUE;
        for(int i=index;i<length;i++) {
            int left = coinCombination(arr, amount-arr[i], i, count+1, length);
            min = Math.min(left, min);
        }
        return min;
    }
}
