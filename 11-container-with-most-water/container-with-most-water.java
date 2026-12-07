class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0,r=n-1;
        int maxi=0;
       while(l<=r){
             
            int mini=Math.min(height[l],height[r]);
            int width=r-l;
            int area=mini*width;
            
            maxi=Math.max(maxi,area);
            if(height[l]<height[r])l++;
            else r--;
        }
        return maxi;
    }
}