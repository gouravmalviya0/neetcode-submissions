class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int r = obstacleGrid.length;
        int c = obstacleGrid[0].length;

        int dp[][] = new int[r][c+1];

        for(int[] arr : dp) {
            Arrays.fill(arr, -1);
        }

        return uniquePaths(r-1,c-1,obstacleGrid, dp);
    }

    public int uniquePaths(int r, int c, int[][] obstacleGrid, int dp[][]) {
        if (r < 0 || c < 0) {
            return 0;
        }
        if(obstacleGrid[r][c] == 1) {
            return 0;
        }

        if (r == 0 && c == 0) {
            return 1;
        }

        if(dp[r][c] != -1) {
            return dp[r][c];
        }

        int left = uniquePaths(r, c-1, obstacleGrid, dp);
        int up = uniquePaths(r-1, c, obstacleGrid, dp);

        return dp[r][c] = left + up;
    }
}