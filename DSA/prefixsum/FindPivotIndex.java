package DSA.prefixsum;

public class FindPivotIndex {
    /*
     * program to find and returns the index where the sum of the elements on the left is equal to the sum of the elements on the right in an integer array. If no such index exists, it returns -1.
     * 
     * Approach: 
     * 1. Find the sum of the array
     * 2. Find the sum of the right side of the array by : sum - left - nums[i];
     * 3. Find the sum of the left side of the array : in the last line of the loop : left +=nums[i]
     */


}



/*
NOTES & INTUITION (total sum + running left sum):
- right sum at i = total - left - nums[i], so no separate suffix array is needed.
- Check left == right BEFORE adding nums[i] to left (the pivot itself is in neither side).
- Scanning from i = 0 returns the LEFTMOST pivot; index 0 works when the rest sums to 0.
- Method is named findMiddleIndex (LC 1991) - same logic as LC 724 Find Pivot Index.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int findMiddleIndex(int[] nums) {
//         int sum = 0;
//         for (int elem : nums) {
//             sum += elem;
//         }
//         int left = 0;
        
//         for (int i = 0; i < nums.length; i++) {
//             int right = sum - left - nums[i];

//             if (left == right) {
//                 return i;
//             }

//             left+=nums[i];

//         }
//         return -1;
//     }
// }