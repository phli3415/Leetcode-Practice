class Solution {
    Map<Integer, Boolean> mem;
    public boolean wordBreak(String s, List<String> wordDict) {
        mem = new HashMap<>();
        return recursion(s, wordDict, 0);

    }

    public boolean recursion(String s, List<String> wordDict, int index){
        if(index>=s.length()){
            return true;
        }
        else if(mem.containsKey(index)){
            return mem.get(index);
        }
        
        String str = "";
        for(int i = index; i<s.length(); i++){
            str += s.charAt(i);
            if(wordDict.contains(str)){
                if(recursion(s, wordDict, i+1)){
                    mem.put(index, true);
                    return true;
                }
            }
        }
        mem.put(index, false);
        return false;

    }
}