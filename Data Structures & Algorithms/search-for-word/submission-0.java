class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        int[][] visited = new int[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(existHelper(board, word, 0, i, j, visited)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean existHelper(char[][] board, String word, int srcIndex, int i, int j, int[][] visited) {
        if(srcIndex == word.length()){
            return true;
        }

        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length || word.charAt(srcIndex) != board[i][j] || visited[i][j] == 1){
            return false;
        }

        visited[i][j] = 1;

        boolean res = existHelper(board, word, srcIndex + 1, i, j + 1, visited) || 
        existHelper(board, word, srcIndex + 1, i + 1, j, visited) || 
        existHelper(board, word, srcIndex + 1, i, j - 1, visited) ||
        existHelper(board, word, srcIndex + 1, i - 1, j, visited);

        visited[i][j] = 0;

        return res;


    }
}
