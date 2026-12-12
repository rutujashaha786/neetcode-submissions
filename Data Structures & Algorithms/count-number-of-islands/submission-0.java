class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];

        int count = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == '1' && visited[i][j] == 0){
                    dfs(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid, int[][] visited, int i, int j){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || visited[i][j] == 1 || grid[i][j] == '0'){
            return;
        }

        visited[i][j] = 1;
        dfs(grid, visited, i - 1, j);
        dfs(grid, visited, i, j + 1);
        dfs(grid, visited, i + 1, j);
        dfs(grid, visited, i, j - 1);

    }
}
