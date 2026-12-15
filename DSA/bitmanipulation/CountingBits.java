package DSA.bitmanipulation;

public class CountingBits {


    /*
    NOTES & INTUITION (Bit helper - unset i-th bit):
    - Mask = all 1s except position (i-1): ~(1 << (i - 1)); n & mask clears it.
    - Here i is 1-based (i = 1 -> lowest bit).
    - Related: n & (n - 1) clears the LOWEST set bit; n & -n isolates it.
    - Time: O(1), Space: O(1).
    */
    // to unset the ith bit
    public static int unsetIthBit(int n, int i) {
        int mask = ~(1 << (i - 1));
        return n & mask;
    }

/*
 * Given an integer n, return an array ans of length n + 1 such that for each i (0 <= i <= n), ans[i] is the number of 1's in the binary representation of i.
 * 
 * 
 * 
 * to remove ith set bit of the number
 * num= num-(num & -num);                   ---> this approach is used in fenvick tree
 */

//  Example 1:

// Input: n = 2
// Output: [0,1,1]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10


// Example 2:
// Input: n = 5
// Output: [0,1,1,2,1,2]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10
// 3 --> 11
// 4 --> 100
// 5 --> 101


}


//bruteforce
/*
NOTES & INTUITION (Brute force - check all 32 bits):
- For each i, test every bit position j with (i & (1 << j)) != 0.
- Simple but does 32 checks per number regardless of value.
- Time: O(32 * n) = O(n log MAX), Space: O(1) extra (output excluded).
*/

// class Solution {             //brute force
//     public int[] countBits(int n) {

//         int[] arr = new int[n + 1];
//         for (int i = 0; i <= n; i++) {
//             int count = 0;
//             for (int j = 0; j < 32; j++) {
//                 if((i & (1 << j ))!= 0) {
//                     count++;
//                 }

//             }
//             arr[i] = count;
//         }
//         return arr;
//     }
// }





//optimized
/*
NOTES & INTUITION (DP using right shift):
- i >> 1 drops the last bit, so bits(i) = bits(i >> 1) + (last bit = i & 1).
- i >> 1 < i, so its answer is already computed -> bottom-up DP.
- arr[0] = 0 by default; loop starts at 1.
- Time: O(n), Space: O(1) extra (output excluded).
*/

// class Solution {        // dp-----  The number of 1-bits in the binary representation of a number i can be determined by the number of 1-bits in i / 2 (which is i >> 1) plus 1 if i is odd (i & 1).
//     public int[] countBits(int n) {
//         int[] arr = new int[n + 1];
        
//         for (int i = 1; i <= n; i++) {
//             arr[i] = arr[i >> 1] + (i & 1);
//         }
        
//         return arr;
//     }
// }


/*
NOTES & INTUITION (DP with /2 and %2):
- Same recurrence as above in plain arithmetic: even i has the same bits as
  i/2 (just a 0 appended); odd i has one more.
- Time: O(n), Space: O(1) extra (output excluded).
*/
// class Solution {                            // simplest version of dp
//     public int[] countBits(int n) {
//         int[] arr= new int[n+1];
//         for(int i=1; i<=n;i++){
//             if(i%2==0){
//                 arr[i]= arr[i/2];
//             }else arr[i] = arr[i/2] +1;
//         }
//         return arr;
//     }
// }





// optimistt way-------Kernighan's algorithm.: is an efficient way to count the number of set bits (1-bits) in an integer's binary representation. The key insight is that the operation  k=k&(k−1) removes the lowest set bit from k


//
//
/*
NOTES & INTUITION (Brian Kernighan per number):
- k & (k - 1) removes the lowest set bit; loop count = number of set bits.
- Faster than the 32-bit scan, but still per-number work; the DP versions
  are strictly O(n) overall.
- (DP variant of this idea: arr[i] = arr[i & (i - 1)] + 1.)
- Time: O(n * popcount) <= O(n log n), Space: O(1) extra.
*/
//class Solution {
//    public int[] countBits(int n) {
//        int[] arr = new int[n + 1];
//
//        for (int i = 1; i <= n; i++) {
//            int count =0;
//            int k=i;
//            while(k>0){
//                 k=k&(k-1);         // main part
//                 count++;
//            }
//            arr[i]=count;
//
//        }
//
//        return arr;
//    }
//}






