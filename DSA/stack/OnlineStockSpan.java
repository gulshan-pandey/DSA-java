package DSA.stack;

import java.util.Stack;

public class  OnlineStockSpan{

    /*
     * Design an algorithm that collects daily price quotes for some stock and returns the span of that stock's price for the current day.

        The span of the stock's price in one day is the maximum number of consecutive days (starting from that day and going backward) for which the stock price was less than or equal to the price of that day.

        For example, if the prices of the stock in the last four days is [7,2,1,2] and the price of the stock today is 2, then the span of today is 4 because starting from today, the price of the stock was less than or equal 2 for 4 consecutive days.
        Also, if the prices of the stock in the last four days is [7,34,1,2] and the price of the stock today is 8, then the span of today is 3 because starting from today, the price of the stock was less than or equal 8 for 3 consecutive days.
        Implement the StockSpanner class:

        StockSpanner() Initializes the object of the class.
        int next(int price) Returns the span of the stock's price given that today's price is price.
        

        Example 1:

        Input
        ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
        [[], [100], [80], [60], [70], [60], [75], [85]]
        Output
        [null, 1, 1, 1, 2, 1, 4, 6]

        Explanation
        StockSpanner stockSpanner = new StockSpanner();
        stockSpanner.next(100); // return 1
        stockSpanner.next(80);  // return 1
        stockSpanner.next(60);  // return 1
        stockSpanner.next(70);  // return 2
        stockSpanner.next(60);  // return 1
        stockSpanner.next(75);  // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
        stockSpanner.next(85);  // return 6
     */
}



//  Brute force Arraylist Approach

/*
NOTES & INTUITION (brute force - scan back over all prices):
- Store every price; for a new price walk backwards until a price > today's.
- Span = distance to that bigger price (size-1-i); if none, span = all days (size).
- Time: O(n) per call -> O(n^2) total for decreasing-then-increasing inputs,
  Space: O(n).
*/
// class StockSpanner {
//     private ArrayList<Integer> stock;

//     public StockSpanner() {
//         stock = new ArrayList<>();
//     }

//     public int next(int price) {
//         stock.add(price);
//         for (int i = stock.size() - 2; i >= 0; i--) {
//             if (stock.get(i) > price) {
//                 return stock.size() - 1 - i;
//             }
//         }
//         return stock.size();
//     }
// }






/*
NOTES & INTUITION (monotonic stack of [price, span] pairs):
- Span = distance to the previous GREATER price (a "previous greater element" problem).
- Stack keeps prices strictly decreasing (bottom -> top). Each entry stores its
  own span = how many days it already "absorbed".
- New price: pop every entry with price <= today and add its span to ans (those days
  are all <= today too). Then push [price, ans].
- Popped days are never needed again: today is >= them and more recent.
- Note: `new Stack()` is a raw type (compiler warning only).
- Time: amortized O(1) per next() (each price pushed/popped once), Space: O(n).
*/
class StockSpanner {

    Stack<int[] > stack;          // we will put array in the stack which contains [prise,ans]
    
    public StockSpanner() {
        stack=new Stack();
    }
    
    public int next(int price) {
        int ans =1;
        //monotonically increasing stack
        while(!stack.isEmpty() && stack.peek()[0]<=price){
             ans+=(stack.pop()[1]);
        }
        stack.push(new int[] {price,ans});

        return ans;
    }
}




// ALTERNATIVELY


// using 2 stacks


/*
NOTES & INTUITION (two parallel stacks):
- Same monotonic-stack idea, but price and span live in two stacks that are always
  pushed/popped together instead of one int[] pair.
- Pop while prices.peek() <= price, accumulating spans.pop(); then push both.
- Time: amortized O(1) per call, Space: O(n).
*/
// class StockSpanner {
//     private Stack<Integer> prices;
//     private Stack<Integer> spans;

//     public StockSpanner() {
//         prices = new Stack<>();
//         spans = new Stack<>();
//     }
    
//     public int next(int price) {
//         int span = 1;
//         while(!prices.isEmpty()&& prices.peek()<=price){
//             span+=spans.pop();
//             prices.pop();
//         }

//         prices.push(price);
//         spans.push(span);
//         return span;

//     }
// }




