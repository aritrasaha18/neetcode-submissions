class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int maxProfit = Integer.MIN_VALUE;
        for(int i = 1;i<prices.length;i++){
            int sum = prices[i]-prices[l];
            if(sum<0){
                l++;
            }
            if(prices[i]<=prices[l]){
                l=i;
            }
            else{
                maxProfit = Math.max(maxProfit,sum);
            }
        }
        if(maxProfit==Integer.MIN_VALUE){
            return 0;
        }
        return maxProfit;
    }
}
