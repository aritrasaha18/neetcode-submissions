class Solution {
    public int maxProfit(int[] prices) {
        int index = 0;
        int profit = 0;
        int min = prices[0];
        for(int i = 0;i<prices.length;i++){
            if(prices[i]<min){
                min = prices[i];
                index = i;
            }
            profit = Math.max(prices[i]-prices[index],profit);
        }
        return profit;
    }
}
