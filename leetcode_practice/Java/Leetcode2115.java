class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        List<String> res = new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();
        Map<String, Integer> missing = new HashMap<>();

        for(int i = 0; i < recipes.length; i++){
            missing.put(recipes[i], ingredients.get(i).size());
            for(String str: ingredients.get(i)){
                List <String> ing = map.getOrDefault(str, new ArrayList<>());
                ing.add(recipes[i]);
                map.put(str, ing);
            }
        }

        Queue<String> canCook = new ArrayDeque<>();

        for(String str: supplies){
            canCook.add(str);
        }

        while(!canCook.isEmpty()){
            String ingredient = canCook.poll();
            for(String recipe: map.getOrDefault(ingredient, new ArrayList<>())){
                missing.put(recipe, missing.get(recipe) - 1);
                if(missing.get(recipe) == 0){
                    canCook.add(recipe);
                    res.add(recipe);
                }
            }
        }

        return res;
    }
}