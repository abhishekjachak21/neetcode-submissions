class Solution {
    public int maxProfit(int[] prices) {
       
        int maxP = 0;

//multiple stock buy-sell kr sakte h
        for(int i = 1; i<prices.length; i++){
          
          if(prices[i] > prices[i-1]) 
            maxP += prices[i] - prices[i-1];

        }
      
      return maxP;

    }
}