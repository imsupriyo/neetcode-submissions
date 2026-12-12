class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] nums, int target, int idx, List<Integer> temp, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList(temp));
            return;
        }

        for(int i=idx; i<nums.length; i++) {
            if (nums[i] > target)
                continue;
            temp.add(nums[i]);
            dfs(nums, target-nums[i], i, temp, res);
            temp.remove(temp.size()-1);
        }
    }
}
