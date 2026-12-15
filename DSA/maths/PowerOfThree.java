package DSA.maths;
public class PowerOfThree {
    /**
     * Given an integer n, return true if it is a power of three. Otherwise, return false.

    An integer n is a power of three, if there exists an integer x such that n == 3x.

    

    Example 1:

    Input: n = 27
    Output: true
    Explanation: 27 = 33
    Example 2:

    Input: n = 0
    Output: false
    Explanation: There is no x where 3x = 0.
    Example 3:

    Input: n = -1
    Output: false
    Explanation: There is no x where 3x = (-1).
     */
}


/*
NOTES & INTUITION (recursion - keep dividing by 3):
- n <= 0 -> false (0 and negatives are never powers of 3).
- n == 1 -> true (3^0). If n is not divisible by 3 -> false, else recurse on n/3.
- Time: O(log3 n), Space: O(log3 n) recursion stack (a while loop makes it O(1)).
*/
// class Solution {
//     public boolean isPowerOfThree(int n) {
//         if(n <= 0) return false;
//         if(n == 1) return true;
//         if(n%3 != 0)return false;
//         return isPowerOfThree(n / 3);
//     }
// }


//without loop / resursion

/*
NOTES & INTUITION (largest power of 3 in int range):
- 1162261467 = 3^19 = the biggest power of 3 that fits in a 32-bit int.
- 3 is prime, so the ONLY divisors of 3^19 are 3^0 .. 3^19 -> n is a power of 3
  iff n > 0 and 3^19 % n == 0.
- Trick only works for PRIME bases: for base 4, 4^15 % 2 == 0 but 2 is not a
  power of 4.
- Time: O(1), Space: O(1).
*/
class Solution {
    public boolean isPowerOfThree(int n) {
    return n > 0 && 1162261467 % n == 0;
}
} 



/*
NOTES & INTUITION (logarithm):
- If n = 3^k then log3(n) = log10(n) / log10(3) is a whole number k.
- Check fractional part == 0 (logResult - floor(logResult)).
- Caveat: floating-point precision - works with log10, but with Math.log (natural
  log) it fails for n = 243 (gives 4.999...). Epsilon compare is safer.
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public boolean isPowerOfThree(int n) {
//            if  ( n<=0){
//             return false;
//         }
//         double logResult = Math.log10(n) / Math.log10(3);
//         return (logResult - Math.floor(logResult)) == 0;
//     }
// }

