class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int i=0,j=0;
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        while(i<n1 && j<n2){
          if(nums1[i]<nums2[j])
          i++;
          else if(nums1[i]>nums2[j])j++;
          else{
            if (ans.isEmpty() || ans.get(ans.size()-1) != nums1[i]) {
            ans.add(nums1[i]);
            }
            i++;
            j++;
          }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}