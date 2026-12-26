class Solution {
    int [][] dp;
    public int func(int index, int buy, int[] prices, int[][] dp){
        if(index == prices.length){
            return 0;
        }

        if(dp[index][buy] != -1){
            return dp[index][buy];
        }
        int profit = 0;
        if(buy == 1){
            int take = -prices[index] +func(index + 1, 0,prices, dp);
            int skip = func(index + 1,1, prices, dp);

            profit = Math.max(take, skip);
        } else{
            int sell =prices[index] + func(index + 1, 1,prices, dp);
            int skip = func(index + 1,0,prices, dp);
            profit = Math.max(sell, skip);
        }
        return dp[index][buy]= profit;
    }
    public int maxProfit(int[] prices){
        dp = new int[prices.length][2];
        for(int i =0; i<prices.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return func(0, 1, prices,dp);
    }
}