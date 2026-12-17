class Solution {
    public void check(int l, List<List<Integer>> ans ,int[] nums,List<Integer> per,int []visited){
        if(l==nums.length){
            ans.add(new ArrayList<>(per));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]==1)
            {continue;
            }
            visited[i]=1;
            per.add(nums[i]);
            check(l+1,ans,nums,per,visited);
            per.remove(per.size()-1);
            visited[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans =new ArrayList<>();
        List<Integer> per=new ArrayList<>();
        int []visited=new int[nums.length];
        check(0,ans,nums,per,visited);
        return ans;
    }
}