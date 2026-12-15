package DSA.arrays;

public class BestTimeToBuyAndSellStockII {
    
    /**
     * 
     * You are given an integer array prices where prices[i] is the price of a given stock on the ith day.

        On each day, you may decide to buy and/or sell the stock. You can only hold at most one share of the stock at any time. However, you can buy it then immediately sell it on the same day.

        Find and return the maximum profit you can achieve.

        

        Example 1:

        Input: prices = [7,1,5,3,6,4]
        Output: 7
        Explanation: Buy on day 2 (price = 1) and sell on day 3 (price = 5), profit = 5-1 = 4.
        Then buy on day 4 (price = 3) and sell on day 5 (price = 6), profit = 6-3 = 3.
        Total profit is 4 + 3 = 7.
        Example 2:

        Input: prices = [1,2,3,4,5]
        Output: 4
        Explanation: Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
        Total profit is 4.
        Example 3:

        Input: prices = [7,6,4,3,1]
        Output: 0
        Explanation: There is no way to make a positive profit, so we never buy the stock to achieve the maximum profit of 0.
     */
}






/*
NOTES & INTUITION (peak-valley: buy at valley, sell at peak):
- `curr` = buy price. When the price drops (p[i] < p[i-1]) the previous day was
  a peak -> sell there (add p[i-1] - curr) and buy again at p[i].
- After the loop, the last rising run is never closed, so sell on the last day
  if p[n-1] > curr.
- Variable is named `cost` but it actually stores total profit.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int maxProfit(int[] p) {
//         int n = p.length;
//         int cost = 0;
//         int curr = p[0]; // Buying price
        
//         for (int i = 1; i < n; i++) {
//             if (p[i] < p[i-1]) { // Price dropped, sell previous stock
//                 cost += p[i-1] - curr; // Profit from the previous high
//                 curr = p[i]; // Buy at new lower price
//             }
//         }

//         // Handle case for the last day
//         if (p[n-1] > curr) {
//             cost += p[n-1] - curr; // Sell at the last day's price
//         }
        
//         return cost;
//     }
// }




/*
NOTES & INTUITION (Greedy: add every positive day-to-day difference):
- Unlimited transactions -> any rising segment a<b<c gives profit c-a = (b-a)+(c-b),
  so summing each positive p[i]-p[i-1] equals buying at every valley and selling
  at every peak.
- Never add negative differences (just don't hold the stock on those days).
- Simpler than peak-valley, no end-of-array special case.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int maxProfit(int[] p) {
        int n = p.length;
        int cost = 0;
        
        for (int i = 1; i < n; i++) {
            if (p[i] > p[i-1]) { 
                cost += p[i]-p[i-1]; 
            }
        }
        
        return cost;
    }
}
