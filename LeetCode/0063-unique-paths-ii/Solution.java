import java.util.Arrays;
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int row = obstacleGrid.length;
        int col = obstacleGrid[0].length;
        int[][] dp = new int[row][col];
        for (int i = 0; i < row; i++) {
            Arrays.fill(dp[i], -1);
        }
        return findPath(row, col, 0, 0, dp, obstacleGrid);
    }
    public int findPath(int m, int n, int i, int j,
                        int[][] dp, int[][] obstacleGrid) {

        if (i >= m || j >= n)
            return 0;

        if (obstacleGrid[i][j] == 1)
            return 0;

        if (i == m-1 && j == n-1)
            return 1;

        if (dp[i][j] != -1)
            return dp[i][j];

        dp[i][j] = findPath(m,n,i,j+1,dp,obstacleGrid)
                 + findPath(m,n,i+1,j,dp,obstacleGrid);

        return dp[i][j];
    }
}