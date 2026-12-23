class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();

        int m = heights.length;
        int n = heights[0].length;

        int[][] pacificVisited = new int[m][n];
        int[][] atlanticVisited = new int[m][n];

        //multi-src DFS cells call to horizontal (top/bottom) row with respective ocean visited
        for(int j = 0; j < n; j++){
            dfs(0, j, heights, pacificVisited, Integer.MIN_VALUE);
            dfs(m - 1, j, heights, atlanticVisited, Integer.MIN_VALUE);
        }

        //multi-src DFS cells call to vertical (left/right) row with respective ocean visited
        for(int i = 0; i < m; i++){
            dfs(i, 0, heights, pacificVisited, Integer.MIN_VALUE);
            dfs(i, n - 1, heights, atlanticVisited, Integer.MIN_VALUE);
        }

        //Find intersection 
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(pacificVisited[i][j] == 1 && atlanticVisited[i][j] == 1){
                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    res.add(list);
                }
            }
        }
        return res;
    }

    public void dfs(int i, int j, int[][] heights, int[][] visited, int prevHeight){
        if(i < 0 || j < 0 || i >= heights.length || j >= heights[0].length || visited[i][j] == 1 || heights[i][j] < prevHeight){
            return;
        }
        visited[i][j] = 1;
        dfs(i - 1, j, heights, visited, heights[i][j]);
        dfs(i, j + 1, heights, visited, heights[i][j]);
        dfs(i + 1, j, heights, visited, heights[i][j]);
        dfs(i, j - 1, heights, visited, heights[i][j]);

    }
}
