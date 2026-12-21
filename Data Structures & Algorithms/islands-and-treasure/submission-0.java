class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] visited = new int[m][n];
        Queue<int[]> q = new ArrayDeque<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0){
                    q.add(new int[]{i, j});
                    visited[i][j] = 1;
                }
            }
        }

        int level = -1;

        int[] x = {-1, 0, 1, 0};
        int[] y = {0, 1, 0, -1};

        while(!q.isEmpty()){
            int size = q.size();
            level++;

            for(int i = 0; i < size; i++){
                int[] node = q.remove();
                int px = node[0];
                int py = node[1];
                if(grid[px][py] == 2147483647){
                    grid[px][py] = level;
                }

                for(int l = 0; l < 4; l++){
                    int nx = px + x[l];
                    int ny = py + y[l];

                    if(nx >= 0 && ny >= 0 && nx < m && ny < n && grid[nx][ny] != -1 && visited[nx][ny] == 0){
                        q.add(new int[]{nx, ny});
                        visited[nx][ny] = 1;
                    }
                }       
            }


        }

    }
}
