package DSA.greedy;

public class LemonadeChange {
    /*
     * 
     * 
        At a lemonade stand, each lemonade costs $5. Customers are standing in a queue to buy from you and order one at a time (in the order specified by bills). Each customer will only buy one lemonade and pay with either a $5, $10, or $20 bill. You must provide the correct change to each customer so that the net transaction is that the customer pays $5.

        Note that you do not have any change in hand at first.

        Given an integer array bills where bills[i] is the bill the ith customer pays, return true if you can provide every customer with the correct change, or false otherwise.

        

        Example 1:

        Input: bills = [5,5,5,10,20]
        Output: true
        Explanation: 
        From the first 3 customers, we collect three $5 bills in order.
        From the fourth customer, we collect a $10 bill and give back a $5.
        From the fifth customer, we give a $10 bill and a $5 bill.
        Since all customers got correct change, we output true.


        Example 2:

        Input: bills = [5,5,10,10,20]
        Output: false
        Explanation: 
        From the first two customers in order, we collect two $5 bills.
        For the next two customers in order, we collect a $10 bill and give back a $5 bill.
        For the last customer, we can not give the change of $15 back because we only have two $10 bills.
        Since not every customer received the correct change, the answer is false.
     */

}


//greedy approach

/*
NOTES & INTUITION (Greedy, count $5 and $10 bills):
- Only $5 and $10 are useful as change ($20 is never given back), so track counts.
- $10 -> need one $5. $20 -> prefer $10 + $5 (save $5s, they are more flexible),
  else three $5s. Anything else -> false.
- Combined conditions in one if-else chain: e.g. a $10 with no $5 falls through
  to the final `else return false`.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean lemonadeChange(int[] bills) {
        
//         int fives=0;
//         int tens =0;
    
//         for(int elem : bills){
//             if(elem==5){
//                 fives++;
//             }else if(elem==10 && fives>0){
//                 tens++;
//                 fives--;
//             }else if(elem==20 &&(tens>0 && fives>0)){
//                 fives--;
//                 tens--;
//             }else if(elem==20 && fives>2){
//                 fives-=3;
//             }else return false;  
//         }
//         return true;

//     }
// }




// most efficient version of greedy



/*
NOTES & INTUITION (Same greedy, nested by bill type):
- Branch on the bill first (5 / 10 / else 20), then check available change inside.
- Key greedy choice for $20: use $10 + $5 before 5+5+5, because $5 is needed
  for both $10 and $20 customers while $10 only helps $20 ones.
- Same logic as above, just clearer structure.
- Time: O(n), Space: O(1).
*/
class Solution {
    public boolean lemonadeChange(int[] bills) {
     int five = 0,ten = 0;
      for(int x : bills){
        if(x == 5) five++;
        else if(x==10){
            if(five>0){
                five--;
                ten++;
            }else return false;
        }
        else{
            if(ten>0 && five>0){
                ten--;
                five--;
            }else if(five>2) five-=3;
            else return false;
        }
      }
      return true;
    }
}