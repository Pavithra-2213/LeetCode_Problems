class Solution {
    public int[] twoSum(int[] nums, int target) {
        int need =0;
        int n=nums.length;
        // HashMap<Integer,Integer> mp=new HashMap<>();      --->time complexity o(n)
        // for(int i=0;i<n;i++){                                 Space complexity o(n) we should only constant space o(1) so use two pointer to eliminate hashmap and map sc as o(n);
        //     int curr=nums[i];
        //     need=target-curr;                         
        //     if(mp.containsKey(need))
        //     {
        //         a[0]=mp.get(need)+1;
        //         a[1]=i+1;
        //     }
        //     mp.put(curr,i);
        // }
        int left=0;
        int right=n-1;
        while(left<right){
            need=nums[left]+nums[right];
            if(need==target){
               return new int[]{left+1 ,right+1};
            }
            else if(nums[left]+nums[right]>target){
                right--;
            }
            else left++;
        }
        return new int[]{-1,-1};
        }
}