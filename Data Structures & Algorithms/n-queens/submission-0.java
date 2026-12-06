class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];
        solveNQueensHelper(0, n, res, visited);
        return res;
    }

    public void solveNQueensHelper(int row, int n, List<List<String>> res,  boolean[][] visited){
        if(row == n){
            List<String> boardConfig = new ArrayList<>();
            for(int i = 0; i < n; i++){
                StringBuilder sb = new StringBuilder();
                for(int j = 0; j < n; j++){
                    if(visited[i][j] == true){
                        sb.append('Q');
                    }
                    else{
                        sb.append('.');
                    }
                }
                boardConfig.add(sb.toString());
            }
            res.add(boardConfig);
            return;
        }
        for(int i = 0; i < n; i++){
            if(isSafe(visited, row, i, n)){
                visited[row][i] = true;
                solveNQueensHelper(row + 1, n, res, visited);
                visited[row][i] = false;
            }
        }
    }

    public boolean isSafe(boolean[][] visited, int i, int j, int n){
        //check vertical upper
        for(int row = i - 1; row >= 0; row--){
            if(visited[row][j] == true){
                return false;
            }
        }

        //check right diagonal upper
        for(int row = i - 1, col = j + 1; row >= 0 && col < n; row--, col++){
            if(visited[row][col] == true){
                return false;
            }
        }

        //check left diagonal upper
        for(int row = i - 1, col = j - 1; row >= 0 && col >= 0; row--, col--){
            if(visited[row][col] == true){
                return false;
            }
        }

        return true;

    }
}
