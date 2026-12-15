package DSA.maths;

import java.util.HashSet;

public class HappyNumber {
    /**
     * Write an algorithm to determine if a number n is happy.

        A happy number is a number defined by the following process:

        Starting with any positive integer, replace the number by the sum of the squares of its digits.
        Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle which does not include 1.
        Those numbers for which this process ends in 1 are happy.
        Return true if n is a happy number, and false if not.

        

        Example 1:

        Input: n = 19
        Output: true
        Explanation:
        12 + 92 = 82
        82 + 22 = 68
        62 + 82 = 100
        12 + 02 + 02 = 1
        Example 2:

        Input: n = 2
        Output: false
 
     * 
     */
}




/*
NOTES & INTUITION (cycle detection with a HashSet):
- Repeatedly replace n with the sum of squares of its digits. It either reaches 1 or loops.
- Store every value seen; if we see a value again -> cycle without 1 -> not happy.
- getNext: digit = n % 10, n /= 10 extracts digits without converting to a String.
- Alternative O(1) space: Floyd's slow/fast pointers (slow = next(n), fast = next(next(n))).
- Time: O(log n) per step, few steps (values quickly drop below ~243), Space: O(number of steps).
*/
class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> seen = new HashSet<>();
        
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = getNext(n);
        }
        
        return n == 1;
    }
    
    private int getNext(int n) {
        int totalSum = 0;
        while (n > 0) {
            int digit = n % 10;
            totalSum += digit * digit;
            n /= 10;
        }
        return totalSum;
    }
}





/*
NOTES & INTUITION (String digits + HashSet):
- Same cycle-detection idea, but digits are read from the String form of the number.
- Character.getNumericValue(ch) gives the digit; Math.pow returns double, hence the (int) cast.
- Return true as soon as the sum is 1; return false if the sum was already in the set.
- Works, but the String conversion and Math.pow make it slower than the % 10 version above.
- Time: O(log n) per step, Space: O(number of steps).
*/
// class Solution {
//     public boolean isHappy(int n) {
//         var set = new HashSet<Integer>();
//         String test = Integer.toString(n);
//     while(true){
//         int temp=0;
//         set.add(Integer.valueOf(test));
//         for(int i=0; i<test.length(); i++){
//             temp += (int)(Math.pow(Character.getNumericValue(test.charAt(i)), 2));
//         }
//         if(temp==1) return true;
//         else if(set.contains(temp)) return false;
//         else test = Integer.toString(temp);
//     }

//     }
// }



















