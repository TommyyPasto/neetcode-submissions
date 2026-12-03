class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 0;

        int max = 0;

        while(r < prices.length-1){

            r++; //sposto r a prescindere

            if(prices[r] < prices[l]){
                l = r;
            }

            int profit = prices[r] - prices[l];

            if(profit > max)
                max = profit;

        } 

        return max;

    }
}
