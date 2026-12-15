package DSA.maths;
public class PowerOfTwo {

/*
 Example 1:

Input: n = 1
Output: true
Explanation: 2^0 = 1

 
Example 2:

Input: n = 16
Output: true
Explanation: 2^4 = 16


Example 3:

Input: n = 3
Output: false

 */


}




//  number has exactly one bit set in its binary representation using the bitwise operation (n & -n) == n


/*
NOTES & INTUITION (n & (n-1) clears the lowest set bit):
- A power of 2 has exactly ONE set bit (e.g. 16 = 10000).
- n-1 flips that bit to 0 and all lower bits to 1 (15 = 01111), so n & (n-1) == 0
  only when n had a single set bit.
- n > 0 check is essential: 0 & -1 == 0 (would wrongly pass), and negatives
  (e.g. MIN_VALUE = 1000...0) also have one bit set.
- The n == 0 line is redundant once n > 0 is checked.
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         if(n==0) return false;
//         if(n>0 && (n &(n-1)) ==0){
//             return true;
//         }else return false;
//     }
// }




/*
NOTES & INTUITION (one-liner of n & (n-1)):
- Same trick as above, written as a single boolean expression.
- && short-circuits, so non-positive n never reaches the bit test.
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         return n > 0 && (n & (n - 1)) == 0;
//     }
// }


/*
NOTES & INTUITION (n & -n isolates the lowest set bit):
- -n is two's complement (~n + 1), so n & -n keeps only the LOWEST set bit of n.
- If that lowest bit equals n itself, n has only one set bit -> power of 2.
- Again n > 0 needed (MIN_VALUE & -MIN_VALUE == MIN_VALUE would pass otherwise).
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         if(n>0 &&((n & -n)==n)){
//             return true;
//         } else return false;

//     }
// }

/*
NOTES & INTUITION (one-liner of n & -n):
- Same lowest-set-bit check in one expression.
- Note: every solution in this file is commented out (no active Solution class).
- Alternatives: Integer.bitCount(n) == 1 (with n > 0), or 2^30 % n == 0 (n > 0).
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         return n > 0 && (n & -n) == n;
//     }
// }




