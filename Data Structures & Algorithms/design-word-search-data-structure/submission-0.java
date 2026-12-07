class Node{
    boolean isEndOfWord;
    Node[] children;

    public Node(){
        isEndOfWord = false;
        children = new Node[26];
    }
}
class WordDictionary {
    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node current = root;

        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            int k = ch - 'a';

            if(current.children[k] == null){
                Node newnode = new Node();
                current.children[k] = newnode;
            }
            current = current.children[k];
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        Node cur = root;
        return searchRecursive(word, 0, cur);
    }

    public boolean searchRecursive(String word, int i, Node cur) {
        if(i == word.length()){
            return cur.isEndOfWord;
        }
        char ch = word.charAt(i);
        if(ch == '.'){
            for(int m = 0; m < 26; m++){
                if(cur.children[m] != null){
                    if(searchRecursive(word, i + 1, cur.children[m])){
                        return true;
                    }
                }
            }
            return false;
        }
        else{
            if(cur.children[ch-'a'] == null){
                return false;
            }
            return searchRecursive(word, i + 1, cur.children[ch-'a']);
        }
    }
}
