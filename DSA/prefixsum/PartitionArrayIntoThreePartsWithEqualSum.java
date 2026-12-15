package DSA.prefixsum;

public class PartitionArrayIntoThreePartsWithEqualSum {
    /*
     * 
     * Given an array of integers arr, return true if we can partition the array into three non-empty parts with equal sums.
     * 
     * Input: arr = [0,2,1,-6,6,-7,9,1,2,0,1]
     * Output: true
     * Explanation: 0 + 2 + 1 = -6 + 6 - 7 + 9 + 1 = 2 + 0 + 1
     * 
     * 
     * Input: arr = [0,2,1,-6,6,7,9,-1,2,0,1]
     * Output: false
     *
     * 
     *Input: arr = [3,3,6,5,-2,2,5,1,-9,4]
     *Output: true
     *Explanation: 3 + 3 = 6 = 5 - 2 + 2 + 5 + 1 - 9 + 4

     */


}







/*
NOTES & INTUITION (total sum / 3 + greedy prefix counting):
- If total % 3 != 0 -> impossible. Otherwise each part must sum to target = total / 3.
- Greedily scan with a running sum; every time it hits target, cut (parts++) and
  reset currentsum to 0. Greedy earliest cut is safe.
- `parts >= 3` (not == 3): after 3 cuts the leftover sums to 0 (total - 3*target),
  so extra parts can be merged into the 3rd one. Happens e.g. with target 0
  ([0,0,0,0]) or [1,1,1,1,-1].
- Each counted part is non-empty, since a cut needs at least one element.
- Note: the whole solution is commented out (no active Solution class).
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean canThreePartsEqualSum(int[] arr) {
//         int sum = 0;
//         int currentsum= 0;
//         int partitionsum = 0;
//         for (int i = 0; i < arr.length; i++) {
//             sum += arr[i];
//         }
//         if (sum % 3 == 0) {
//             partitionsum = sum / 3;

//         } else return false;

//         int parts = 0;
//         for (int i = 0; i < arr.length; i++) {
//             currentsum += arr[i];
//             if (currentsum == partitionsum) {
//                 parts++;
//                 currentsum=0;
//             }
//         }

//         return parts>=3;        // parts can be greater than 3
//     }
// }