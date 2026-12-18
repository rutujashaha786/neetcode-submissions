class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] visited = new int[n][m];

        int maxArea = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1 && visited[i][j] == 0){         
                    maxArea = Math.max(maxArea, dfs(grid, i, j, visited));
                }
            }
        }
        return maxArea;
    }

    public int dfs(int[][] grid, int i, int j, int[][] visited) {
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || visited[i][j] == 1 || grid[i][j] == 0){
            return 0;
        }

        visited[i][j] = 1;

        int res = 1 + dfs(grid, i - 1, j, visited) + 
                      dfs(grid, i, j + 1, visited) +
                      dfs(grid, i + 1, j, visited) +
                      dfs(grid, i, j - 1, visited);

        return res;

    }
}
