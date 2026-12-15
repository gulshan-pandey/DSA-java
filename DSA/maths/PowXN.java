package DSA.maths;

public class PowXN {

    /*
     * 
     * Implement pow(x, n), which calculates x raised to the power n (i.e., xn).

 

        Example 1:

        Input: x = 2.00000, n = 10
        Output: 1024.00000
        Example 2:

        Input: x = 2.10000, n = 3
        Output: 9.26100
        Example 3:

        Input: x = 2.00000, n = -2
        Output: 0.25000
        Explanation: 2-2 = 1/22 = 1/4 = 0.25
     */
}




/*
NOTES & INTUITION (recursive fast power / binary exponentiation):
- x^n = (x^(n/2))^2 if n even, (x^(n/2))^2 * x if n odd -> halve n each call.
- Compute `half` ONCE and reuse it; calling pow(x, n/2) twice would be O(n) again.
- Negative n: x^-n = (1/x)^n, so flip x and negate n.
- Gotcha: n = Integer.MIN_VALUE -> -n overflows and stays negative! It still works
  here only because n/2 and n%2 != 0 behave symmetrically for negatives (so pow
  computes x^|n|) - safer to copy n into a long first.
- Time: O(log n), Space: O(log n) recursion stack.
*/
class Solution {
    public double myPow(double x, int n) {
        // Handle the case when n is negative
        if (n < 0) {
            x = 1 / x;
            n = -n;
        }
        return pow(x, n);
    }

    private double pow(double x, int n) {
        // Base case
        if (n == 0) {
            return 1;
        }
        // Recursive case
        double half = pow(x, n / 2);
        if (n % 2 == 0) {
            return half * half; // even
        } else {
            return half * half * x; // odd
        }
    }
}







/*
NOTES & INTUITION (iterative binary exponentiation with bits):
- Read n in binary: for every set bit (power & 1) multiply result by the current x;
  square x and shift power right each step. e.g. x^13 = x^8 * x^4 * x^1.
- Negative n handled in neg(): x = 1/x, then use -n.
- Integer.MIN_VALUE special case: -MIN_VALUE overflows, so use -(n+1) = MAX_VALUE
  and multiply one extra (1/x) at the end.
- Time: O(log n), Space: O(1) (plus one level of indirection via neg()).
*/
// class Solution {
//     public double myPow(double x, int n) {
//         if (n == 0) return 1.0;
        
//         if (n < 0) {
//             return neg(x, n);
//         } else {
//             double result = 1.0;
//             long power = n;  // Use long to handle multiplication
//             while (power > 0) {
//                 if ((power & 1) == 1) {  // If power is odd
//                     result *= x;
//                 }
//                 x *= x;  // Square x
//                 power >>= 1;  // Divide power by 2
//             }
//             return result;
//         }
//     }

//     double neg(double x, int n) {
//         if (n == Integer.MIN_VALUE) {
//             x = 1/x;
//             return myPow(x, -(n + 1)) * x;
//         }
//         x = 1/x;
//         return myPow(x, -n);
//     }
// }

