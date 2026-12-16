class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        dfs(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] nums, int target, int idx, List<Integer> temp, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList(temp));
            return;
        }

        for (int i = idx; i < nums.length; i++) {
            if (i > idx && nums[i] == nums[i-1])    continue;
            if (nums[i] > target)
                break;
            temp.add(nums[i]);
            dfs(nums, target - nums[i], i+1, temp, res);
            temp.remove(temp.size() - 1);
        }
    }
}
