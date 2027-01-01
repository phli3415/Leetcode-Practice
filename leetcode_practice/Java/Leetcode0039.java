class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        res = new ArrayList<>();
        backtrack(candidates, target, new ArrayList<>(), 0);
        return res;
    }

    public void backtrack (int[] candidates, int target, List<Integer> lst, int index){
        if(target == 0){
            res.add(new ArrayList<>(lst));
            return;
        }
        else if(target < 0){
            return;
        }

        for(int i = index; i < candidates.length; i++){
            lst.add(candidates[i]);
            backtrack(candidates, target - candidates[i], lst, i);
            lst.remove(lst.size()-1);
        }
    }
}