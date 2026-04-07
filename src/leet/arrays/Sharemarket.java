package leet.arrays;

/**
 * @author Srikanth L Peresandra
 **/
public class Sharemarket {

    static class Solution {
        public int maxProfit(int[] prices) {
                int previousSharePrice = prices[0],currentSharePrice;
                int maxProfitSum=0, previousProfit=0,profit=0;
                for(int i=1;i<prices.length;i++) {
                    currentSharePrice = prices[i];
                    profit=currentSharePrice-previousSharePrice;
                    if(profit<previousProfit){
                            maxProfitSum+=previousProfit;
                            previousSharePrice=currentSharePrice;
                            profit = 0;
                    }
                    else if(i==prices.length-1 && profit>=previousProfit) {
                        maxProfitSum+=profit;
                    }
                    previousProfit = profit;
                }
            return maxProfitSum>=0?maxProfitSum:0;
            }
    };

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new int[]{7,1,5,3,6,4}));
        System.out.println(solution.maxProfit(new int[]{7,6,4,3,1}));
        System.out.println(solution.maxProfit(new int[]{1,2,3,4,5}));
        System.out.println(solution.maxProfit(new int[]{6,1,3,2,4,7}));
        System.out.println(solution.maxProfit(new int[]{3,2,6,5,0,3}));
    }
}
