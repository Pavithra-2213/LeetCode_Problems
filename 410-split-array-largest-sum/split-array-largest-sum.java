class Solution {
    public static boolean check(int []nums,int mid,int k,int n){
        int seg=1,sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum>mid){
                seg++;
                sum=nums[i];
            }
        }
        if(seg<=k)return true;
        return false;

    }
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int sum=0;
        int low=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            low= Math.max(nums[i],low);
        }
        int high=sum;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(nums,mid,k,n)){
                high=mid-1;
            }
            else low=mid+1;
        }
      return low;
    }
}