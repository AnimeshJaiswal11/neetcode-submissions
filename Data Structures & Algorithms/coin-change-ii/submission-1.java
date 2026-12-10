class Solution {
    public int change(int amount, int[] coins) {
        Map<String, Integer> map = new HashMap<>();
        return helper(amount, 0, coins, map);
    }

    public int helper(int curAmount, int idx, int[] coins, Map<String, Integer> map){
        if(curAmount == 0)
            return 1;
        if(curAmount < 0 || idx >= coins.length)
            return 0;
        String key = curAmount + "#" + idx;
        if(map.containsKey(key))
            return map.get(key);
        int res = helper(curAmount-coins[idx], idx, coins, map) + helper(curAmount, idx+1, coins, map);
        map.put(key, res);
        return res;
    }
}
