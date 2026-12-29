class Solution {

    void check(int i, int[] nums, int target,
               List<List<Integer>> ans, List<Integer> cm) {

        if(target == 0) {
            ans.add(new ArrayList<>(cm));
            return;
        }

        if(i == nums.length) return;

        for(int j = i; j < nums.length; j++) {

            if(j > i && nums[j] == nums[j-1])
                continue;

            if(nums[j] > target)
                break;

            cm.add(nums[j]);

            check(j+1, nums, target-nums[j], ans, cm);

            cm.remove(cm.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] nums, int target) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> cm = new ArrayList<>();

        check(0, nums, target, ans, cm);

        return ans;
    }
}