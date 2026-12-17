class Solution {
    void subset(int i,int[] nums,List<List<Integer>> ans,List<Integer> sub ){
        if(i==nums.length){
            ans.add(new ArrayList<>(sub));
            return;
        }
        subset(i+1,nums,ans,sub);
        sub.add(nums[i]);
        subset(i+1,nums,ans,sub);
        sub.remove(sub.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> sub=new ArrayList<>();
        subset(0,nums,ans,sub);
        return ans;
    }
}
