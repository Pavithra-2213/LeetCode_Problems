class Solution {
    public long minSum(int[] nums1, int[] nums2) {
    long sum1=0;
    long sum2=0;
        int zero=0;
        int z1=0;
        for(int i=0;i< nums1.length;i++){
            if(nums1[i]==0){
                zero++;
            }
            sum1+=nums1[i];
            
        }
            for(int i=0;i<nums2.length;i++){
            if(nums2[i]==0){
                z1++;
            }
            sum2+=nums2[i];
        }
        long min=sum1+zero;
        long max=sum2+z1;
        if(zero==0 && max>sum1)return -1;
        if(z1==0 && min>sum2) return -1;
        return Math.max(min,max);


    }
}