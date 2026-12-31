class Solution {
    Map<Integer, Integer> mem;
    public int coinChange(int[] coins, int amount) {
        mem = new HashMap<>();
        return bq(coins, amount);
    }

    public int bq(int[] coins, int amount) {
        if (mem.containsKey(amount)){
            return mem.get(amount);
        }
        if (amount< 0){
            return -1;
        }
        else if(amount == 0){
            return 0;
        }

        int minCoins = Integer.MAX_VALUE;
        for(int coin: coins){
            int times = bq(coins, amount-coin);
            if(times >=0){
                minCoins = Math.min(times, minCoins);
            }
        }

        mem.put(amount, minCoins == Integer.MAX_VALUE?-1: 1 + minCoins);
        return mem.get(amount);
    }
}