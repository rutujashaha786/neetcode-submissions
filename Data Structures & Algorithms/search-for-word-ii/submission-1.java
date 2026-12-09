class Node{
    Node[] children;
    String word;

    public Node(){
        children = new Node[26];
        word = null;
    }
}
class Solution {
    
    public List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();

        for(String word : words){
            insertWord(word, root);
        }

        List<String> res = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];

        //2d grid traversal
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                dfs(board, root, i, j, res, visited);
            }
        }
        return res;
    }

    public void dfs(char[][] board, Node root, int i, int j, List<String> res, boolean[][] visited){
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || visited[i][j] == true || root.children[board[i][j] - 'a'] == null){
            return;
        }
        if(root.children[board[i][j] - 'a'].word != null){
            res.add(root.children[board[i][j] - 'a'].word);
            root.children[board[i][j] - 'a'].word = null;
        }

        visited[i][j] = true;

        dfs(board, root.children[board[i][j] - 'a'], i - 1, j, res, visited);
        dfs(board, root.children[board[i][j] - 'a'], i, j + 1, res, visited);
        dfs(board, root.children[board[i][j] - 'a'], i + 1, j, res, visited);
        dfs(board, root.children[board[i][j] - 'a'], i, j - 1, res, visited);

        visited[i][j] = false;
    }


    public void insertWord(String word, Node root){
        Node curr = root;

        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            int k = ch - 'a';

            if(curr.children[k] == null){
                Node newNode = new Node();
                curr.children[k] = newNode;
            }
            curr = curr.children[k];
        }

        curr.word = word; //its actual word, not endOfWord marker

    }
}
