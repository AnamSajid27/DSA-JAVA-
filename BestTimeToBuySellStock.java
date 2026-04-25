package Array;

public class BestTimeToBuySellStock {
    public static void main(String[] args) {

        int[] prices = {12,3,4,16,15};
        System.out.println(maxProfit(prices));
    }

    //not optimized solution
    static int profit(int[] stock){
        int maxProfit = 0;
        for(int i = 0;i<stock.length -1;i++){
            for (int j = i+1;j<stock.length;j++ ){
                int val = stock[j] - stock[i];
                if( val > maxProfit){
                    maxProfit = val ;
                }
            }
        }

        return maxProfit;
    }

    static int maxProfit(int[] prices){
        int buy = prices[0];
        int profit = 0;
        for (int i =1;i<prices.length;i++){
            if(prices[i] < buy){
                buy = prices[i];
            } else if(prices[i] - buy >profit){
                profit = prices[i] -buy;
            }
        }
        return profit;
    }
}
