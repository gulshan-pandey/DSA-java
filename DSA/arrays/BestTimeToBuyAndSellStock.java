package DSA.arrays;
public class BestTimeToBuyAndSellStock {
    
    //uses dp
}





/*
NOTES & INTUITION (one pass, track min price so far):
- Best sell on day i = prices[i] - (cheapest price BEFORE day i).
- Keep `min` = lowest buy price seen so far and `profit` = best difference.
- Profit is computed before min is updated, so we never buy and sell on the
  same future day incorrectly (buy always happens before sell).
- profit starts at 0 -> if prices only fall, answer is 0 (the `>0 ?` check is redundant).
- Kadane-like / simple DP thinking: state = min so far.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0;
        int min = prices[0];

        for (int i = 1; i < prices.length; i++) {
            int cost =prices[i]-min;
            profit = Math.max(cost, profit);
            min = Math.min(min, prices[i]);
        }

        return profit>0? profit:0;
    }
}




/*
NOTES & INTUITION (same idea, for-each with MIN/MAX_VALUE init):
- Update min first, then max = max(max, elem - min).
- Because min is updated first, on the first element elem - min = 0, so max
  never stays at Integer.MIN_VALUE -> falling prices correctly return 0.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int maxProfit(int[] prices) {
//         int max = Integer.MIN_VALUE;
//         int min=Integer.MAX_VALUE;
//         for(int elem : prices){
//             min = Math.min(elem,min);
//             max = Math.max(max,elem-min);
//         }
//         return max;
//     }
// }



/*
NOTES & INTUITION (two pointers / sliding window):
- left = buy day, right = sell day.
- If prices[left] < prices[right] -> profitable, update maxProfit.
- Else we found a cheaper (or equal) price -> move buy day: left = right.
- right always moves forward.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int maxProfit(int[] prices) {
       

//         int left=0, right=1; 
//         int maxProfit = 0; 

//         while(right<prices.length){
//             if(prices[left]<prices[right]){
//                 maxProfit = Math.max(maxProfit, prices[right]-prices[left]);
//             }
//             else{
//                 left=right;
//             }
//             right++;
//         }

//         return maxProfit;
//     }
// }


