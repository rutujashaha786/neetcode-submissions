class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        //avoid unnecessary processing edge cases
        if (!wordList.contains(endWord) || beginWord.equals(endWord)) return 0;

        HashSet<String> set = new HashSet<>();
        for(int i = 0; i < wordList.size(); i++){
            set.add(wordList.get(i));
        }
        Queue<String> q = new ArrayDeque<>();
        q.add(beginWord);
        if(set.contains(beginWord)){ //suppose if i/p wordList contains beginWord  
            set.remove(beginWord);
        }

        int level = 0;

        while(!q.isEmpty()){
            int size = q.size();
            level++;

            for(int l = 0; l < size; l++){
                String parent = q.remove();

                if(parent.equals(endWord)) return level;

                for(int i = 0; i < parent.length(); i++){
                    for(char ch = 'a'; ch <= 'z'; ch++){
                        StringBuilder sb = new StringBuilder(parent);
                        sb.setCharAt(i, ch);
                        String result = sb.toString();
                        if(set.contains(result)){
                            q.add(result);
                            set.remove(result);
                        }
                    }
                }
            }
            
        }

        return 0;

    }
}
