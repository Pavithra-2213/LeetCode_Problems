class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int ones=0;
        for(int x:nums){
            if(x==1){
                ones++;
            }
        }
        int zeroes=0;
        for(int i=0;i<ones;i++){
            if(nums[i]==0){
                zeroes++;
            }
        }
        int min=zeroes;
        for (int i = ones; i < n + ones; i++) {

            if (nums[i % n] == 0) {
                zeroes++;
            }

            if (nums[(i - ones + n) % n] == 0) {
                zeroes--;
            }

            min = Math.min(min, zeroes);
        }

        return min;
    }
}