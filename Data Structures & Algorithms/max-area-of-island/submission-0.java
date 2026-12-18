class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] visited = new int[n][m];
        int[] area = new int[1];

        int maxArea = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1 && visited[i][j] == 0){
                    dfs(grid, i, j, visited, area);
                    maxArea = Math.max(area[0], maxArea);
                    area[0] = 0;
                }
            }
        }
        return maxArea;
    }

    public void dfs(int[][] grid, int i, int j, int[][] visited, int[] area) {
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || visited[i][j] == 1 || grid[i][j] == 0){
            return;
        }

        visited[i][j] = 1;
        area[0]++;

        dfs(grid, i - 1, j, visited, area);
        dfs(grid, i, j + 1, visited, area);
        dfs(grid, i + 1, j, visited, area);
        dfs(grid, i, j - 1, visited, area);

    }
}
