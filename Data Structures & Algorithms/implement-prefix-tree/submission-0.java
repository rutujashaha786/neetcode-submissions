class Node{
    Node[] children;
    boolean isEndOfWord;

    public Node(){
        children = new Node[26];
        isEndOfWord = false;
    }

}

class PrefixTree {
    Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        Node current = root;

        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            int k = ch - 'a';

            if(current.children[k] == null){
                Node node = new Node();
                current.children[k] = node;
            }
            current = current.children[k];
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        Node current = root;

        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            int k = ch - 'a';

            if(current.children[k] == null){
                return false;
            }
            current = current.children[k];
        }
        // if(current.isEndOfWord == true){
        //     return true;
        // }
        // else{
        //     return false;
        // }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        Node current = root;

        for(int i = 0; i < prefix.length(); i++){
            char ch = prefix.charAt(i);
            int k = ch - 'a';

            if(current.children[k] == null){
                return false;
            }
            current = current.children[k];
        }
        return true;
    }
}
