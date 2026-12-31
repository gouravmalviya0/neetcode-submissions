class Solution {
    public int minPathSum(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int ans = 0;
        if(r == 1) {
            for(int n : grid[0]) {
                ans+=n;
            }
            return ans;
        }
        int dp[][] = new int [r][c+1];
        for(int[] arr: dp) {
            Arrays.fill(arr, -1);
        }
        return minPathSum(grid, r-1, c-1, dp);
    }

    public int minPathSum(int[][] grid, int r, int c, int[][] dp) {
        if(r == 0 & c == 0) {
            return grid[0][0];
        }

        if(r < 0 || c < 0) {
            return 300;
        }

        if(dp[r][c] != -1) {
            return dp[r][c];
        }
        
        int left = grid[r][c] + minPathSum(grid, r, c-1, dp);
        int up = grid[r][c] + minPathSum(grid, r-1, c, dp);
        return dp[r][c] = Math.min(left,up);
    }
}