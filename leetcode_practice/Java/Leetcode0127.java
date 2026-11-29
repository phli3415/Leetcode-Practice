class Solution {
    Set<String> seen;
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        seen = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        seen.add(beginWord);
        queue.add(beginWord);
        int len = 1;

        while(!queue.isEmpty()){
            for(int i = queue.size(); i > 0; i--){
                String word = queue.poll();
                if(word.equals(endWord)){
                    return len;
                }
                for(String str: neighbors(word, wordList)){
                    queue.add(str);
                }
            }
            len++;
        }
        return 0;

    }

    private List<String> neighbors(String word, List<String> wordList){
        List<String> lst = new ArrayList<>();
        for(String str: wordList){
            if(!seen.contains(str) && compareString(word, str)){
                lst.add(str);
                seen.add(str);
            }
        }
        return lst;
    }

    private boolean compareString(String word1, String word2){
        if(word1.length() != word2.length()){
            return false;
        }

        int count = 0;
        for(int i = 0; i < word1.length(); i++){
            if(word1.charAt(i) != word2.charAt(i)){
                count++;
            }
        }
        return count == 1;
    }
}