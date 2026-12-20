class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int currBuyIndex = 0;
        for(int i = 1 ; i < prices.length; i++){
           maxProfit =  Math.max(prices[i] - prices[currBuyIndex], maxProfit);            
            if(prices[i] < prices[currBuyIndex]){
                currBuyIndex = i;
            } 
        }
        return maxProfit;
    }
}
