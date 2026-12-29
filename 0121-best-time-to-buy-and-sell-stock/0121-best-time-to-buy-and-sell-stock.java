class Solution {
    // public int maxProfit(int[] prices) {
        
    //     int bestBuy = Integer.MAX_VALUE;
    //     int maxProfit = 0;

    //     for(int price : prices){
    //        bestBuy = Math.min(price,bestBuy);
    //          maxProfit= Math.max(maxProfit,price-bestBuy);
    //     }
    //     return maxProfit;
    // }





        public int maxProfit(int[] prices) {
        
        int bestBuy = Integer.MAX_VALUE;
        bestBuy = prices[0];
        int maxProfit = 0;

            for(int i=1; i<prices.length; i++){
                if(bestBuy<prices[i]){
                    maxProfit = Math.max(maxProfit , prices[i]-bestBuy);
                }

                bestBuy = Math.min(bestBuy , prices[i]);
            }
        return maxProfit;
    }
}