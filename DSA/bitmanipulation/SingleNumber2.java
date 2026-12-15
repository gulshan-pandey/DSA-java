package DSA.bitmanipulation;


public class SingleNumber2 {
    
    //     Example 1:

    // Input: nums = [2,2,3,2]
    // Output: 3
    // Example 2:

    // Input: nums = [0,1,0,1,0,1,99]
    // Output: 99

}





/*
NOTES & INTUITION (Sort, then check groups of 3):
- Every number appears 3 times except one -> after sorting, triplets are
  contiguous: (i-1, i, i+1).
- Step i += 3; if nums[i] != nums[i-1] the group is broken -> nums[i-1] is single.
- Edge cases: length 1, and single being the last element (checked up front).
- Modifies input; needs java.util.Arrays import if uncommented.
- Time: O(n log n), Space: O(1) extra.
*/
// class Solution {
//     public int singleNumber(int[] nums) {
       
//        Arrays.sort(nums);
//        if(nums.length==1) return nums[0];            // edge case

//        if(nums[nums.length-1]!=nums[nums.length-2]) return nums[nums.length-1];      // edge case
       
//        for(int i=1; i<nums.length-1; i+=3){
//         if(nums[i]!= nums[i-1]) return nums[i-1];      
//     }
//     return -1;
//     }

// }







/*
NOTES & INTUITION (Count set bits per position, mod 3):
- For each of the 32 bit positions, count how many numbers have that bit set.
- Numbers appearing 3 times add a multiple of 3 to every count, so
  ones % 3 == 1 means the single number has that bit -> set it in ans.
- Bit 31 is included, so negative answers come out right (sign bit).
- Generalizes to "every element appears k times except one" -> use % k.
- (Even slicker O(n)/O(1): the ones/twos bitmask trick, not used here.)
- Time: O(32 * n) = O(n), Space: O(1).
*/
// O(n) solution that uses bit manipulation

// class Solution {
//     public int singleNumber(int[] nums) {
//         int ans = 0;
//         for (int bitInd = 0; bitInd < 32; bitInd++) {
//             int ones = 0; 
//             for (int j = 0; j < nums.length; j++) {
//                 if ((nums[j] & (1 << bitInd)) != 0) { 
//                     ones++;
//                 }
//             }
//             if (ones % 3 == 1) { 
//                 ans = ans | (1 << bitInd);
//             }
//         }
//         return ans;
//     }
// }






