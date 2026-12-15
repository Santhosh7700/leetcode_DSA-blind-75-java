class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int buy=prices[0],sell=0,profit=0;
        for(int i=1;i<n;i++){
            if(prices[i]<buy) buy=prices[i];
            sell=prices[i]-buy;
            if(sell>profit) profit=sell;
        }
        return profit;
    }
}
