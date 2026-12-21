class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] visited = new int[m][n];
        Queue<int[]> q = new ArrayDeque<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                    visited[i][j] = 1;
                }
            }
        }

        int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        int time = -1;

        while(!q.isEmpty()){
            int size = q.size();
            time++;

            for(int i = 0; i < size; i++){
                int[] node = q.remove();

                int px = node[0];
                int py = node[1];

                for(int l = 0; l < 4; l++){
                    int nx = px + dir[l][0];
                    int ny = py + dir[l][1];

                    if(nx >= 0 && ny >= 0 && nx < m && ny < n && grid[nx][ny] != 0 && visited[nx][ny] == 0){
                        visited[nx][ny] = 1;
                        q.add(new int[]{nx, ny});
                    }
                }
            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1 && visited[i][j] == 0){
                    return -1;
                }
            }
        }

        return time == -1 ? 0 : time;
    }
}
