class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    helper(grid, i, j);
                }
            }
        }
        return count;
    }

    private void helper(char[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length
            || grid[row][col] == '0') {
            return;
        }

        grid[row][col] = '0';

        helper(grid, row, col + 1);
        helper(grid, row, col - 1);
        helper(grid, row + 1, col);
        helper(grid, row - 1, col);
    }
}
