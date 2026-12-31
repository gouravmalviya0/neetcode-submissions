class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int r = obstacleGrid.length;
        int c = obstacleGrid[0].length;
        if(obstacleGrid[0][0] == 1) {
            return 0;
        }
        return uniquePaths(r,c,obstacleGrid);
    }

    public int uniquePaths(int r, int c, int[][] obstacleGrid) {
        int[] prev = new int [c];
prev[0] = 1;
        for(int i = 0;i<r;i++) {
            int[] curr = new int [c];
            for(int j=0;j<c;j++) {
                if(i==0 && j==0) {
                    curr[j] = 1;
                } else if(obstacleGrid[i][j] == 1) {
                    curr[j] = 0;
                } else {
                    int left = j != 0 ? curr[j-1] : 0;
                    int up = prev[j];

                    curr[j] = left + up;
                }
        
            }
            prev = curr;
        }
    
        return prev[c-1];
    }
}