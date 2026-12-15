package DSA.twopointers;

import java.util.HashSet;

public class MoveZeros {
    
    /*
     * 
     * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
     * Note that you must do this in-place without making a copy of the array.
     *
     * 
     * Input: nums = [0,1,0,3,12]
       Output: [1,3,12,0,0]
     */

     
   
}




/*
NOTES & INTUITION (write pointer for non-zeros, then fill zeros):
- count = next position to write a non-zero. Scan once and copy every non-zero
  to nums[count++] -> non-zeros stay in their original relative order.
- Everything from count to the end must be zeros -> fill them in a second loop.
- In-place, as required. Null/empty check is just defensive.
- Alternative: swap nums[i] with nums[count] in one pass (fewer writes if few zeros).
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public void moveZeroes(int[] nums) {
//          if (nums == null || nums.length == 0) {
//             return;
//         }
//        int count =0;
//        for(int i=0; i<nums.length; i++){
//         if(nums[i]!=0){
//             nums[count++]=nums[i];
//         }
//        }
//        for(int i=count;i<nums.length;i++){
//         nums[i]= 0;
//        }
//     }
// }