class Solution {
    void Sub(int i,int[] nums,List<Integer> sb,List<List<Integer>>ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(sb));
            return;
        }
        Sub(i+1,nums,sb,ans);
        sb.add(nums[i]);
        Sub(i+1,nums,sb,ans);
        sb.remove(sb.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> sb=new ArrayList<>();
        int i=0;
        Sub(0,nums,sb,ans);
        return ans;

    }
}