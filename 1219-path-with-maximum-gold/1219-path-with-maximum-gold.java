class Solution {
    int[][] directions = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
    int m, n;
    private int dfs(int[][] grid, int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        } 
        int originalGoldValue = grid[i][j];
        grid[i][j] = 0;
        int maxGold = 0;
        for (int[] dir : directions) {
            int new_i = i + dir[0];
            int new_j = j + dir[1];
            maxGold = Math.max(maxGold, dfs(grid, new_i, new_j));
        }
        grid[i][j] = originalGoldValue;
        return originalGoldValue + maxGold;
    }
    public int getMaximumGold(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        int maxGold = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 0) {
                    maxGold = Math.max(maxGold, dfs(grid, i, j));
                }
            }
        }
        return maxGold;
    }
}