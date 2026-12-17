class Solution {
    void check(int i,int [] nums,int target,List<List<Integer>> ans,List<Integer> cm){
        if(target==0){
            ans.add(new ArrayList<>(cm));
            return;
        }
        if(i==nums.length)return;
        if(target>=nums[i]){
            cm.add(nums[i]);
            check(i,nums,target-nums[i],ans,cm);
            cm.remove(cm.size()-1);
        }
        check(i+1,nums,target,ans,cm);
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> cm=new ArrayList<>();
        check(0,nums,target,ans,cm);
        return ans;
    }
}