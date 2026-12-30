class Solution {
    public int minDifference(int[] nums) {
        int n=nums.length;
        if(nums.length<4)return 0;
        Arrays.sort(nums);
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<4;i++){
            int diff=nums[n-4+i]-nums[i];
            ans=Math.min(diff,ans);
        }
        return ans;
    }
}