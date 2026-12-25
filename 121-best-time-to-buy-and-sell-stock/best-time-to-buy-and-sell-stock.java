class Solution {
    public int maxProfit(int[] prices) {
        // int n=prices.length;
        // int max=0;
        // for(int i=0;i<n-1;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(prices[i]<prices[j])
        //         {
        //             int diff=prices[j]-prices[i];
        //             max=Math.max(diff,max);
        //         }
        //     }
        // }
        // return max;
        int max=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            else{
                int p=prices[i]-min;
                max=Math.max(p,max);
            }
        }
        return max;
    }
}