class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<String, Integer> map = new HashMap<>();
        return helper(nums, target, 0, 0, map);
    }

    public int helper(int[] nums, int target, int idx, int cur, Map<String, Integer> map){
        if(idx == nums.length && target == cur)
            return 1;
        if(idx >= nums.length)
            return 0;
        String key = cur + "#" + idx;
        if(map.containsKey(key))
            return map.get(key);
        int res = helper(nums, target, idx+1, cur+nums[idx], map) + helper(nums, target, idx+1, cur-nums[idx], map);
        map.put(key, res);
        return res;
    }
}
