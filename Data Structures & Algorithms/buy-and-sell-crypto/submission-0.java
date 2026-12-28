class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice=prices[0];
        int maxProfit=0;
        int length=prices.length;
        for(int i=1;i<prices.length;i++)
        {
            int current_profit=prices[i]-buyPrice;
            if(current_profit>maxProfit)
            {
                maxProfit=current_profit;
            }
            if(buyPrice>prices[i]){
                buyPrice=prices[i];
            }
        }return maxProfit;
    }
}
