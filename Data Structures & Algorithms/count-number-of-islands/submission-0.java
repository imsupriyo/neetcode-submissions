class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++;
                    helper(grid, visited, i, j);
                }
            }
        }
        return count;
    }

    private void helper(char[][] grid, boolean[][] visited, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length
            || grid[row][col] == '0' || visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        helper(grid, visited, row, col + 1);
        helper(grid, visited, row, col - 1);
        helper(grid, visited, row + 1, col);
        helper(grid, visited, row - 1, col);
    }
}
