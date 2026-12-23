// class Solution {
//     public int[] sortArray(int[] nums) {
//         int n=nums.length;
//         int min=0;
//         for(int i=0;i<n-1;i++){
//             min=i;
//           for( int j=i+1;j<n;j++){
//              if(nums[min]>nums[j]){
//                 min=j;
//              }
//           }
//              int temp=nums[min];
//              nums[min]=nums[i];
//              nums[i]=temp;
//         }
//         return nums;
//     }
// }



class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    public void mergeSort(int[] nums, int low, int high) {
        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(nums, low, mid);
        mergeSort(nums, mid + 1, high);

        merge(nums, low, mid, high);
    }

    public void merge(int[] nums, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        while (j <= high) {
            temp[k++] = nums[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            nums[low + x] = temp[x];
        }
    }
}
