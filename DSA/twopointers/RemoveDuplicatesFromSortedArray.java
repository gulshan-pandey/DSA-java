package DSA.twopointers;

public class removeDuplicates {
    
    // Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same. Then return the number of unique elements in nums.

    /*
        * Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same. Then return the number of unique elements in nums.

        Consider the number of unique elements of nums to be k, to get accepted, you need to do the following things:

        Change the array nums such that the first k elements of nums contain the unique elements in the order they were present in nums initially. The remaining elements of nums are not important as well as the size of nums.
        Return k.
     * 
     * 
     * Example 1:

        Input: nums = [1,1,2]
        Output: 2, nums = [1,2,_]
        Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
        It does not matter what you leave beyond the returned k (hence they are underscores).

        
        Example 2:

        Input: nums = [0,0,1,1,1,2,2,3,3,4]
        Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
        Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
        It does not matter what you leave beyond the returned k (hence they are underscores).
     * 
     * 
     */
}





/*
NOTES & INTUITION (two pointers, slow writer / fast reader):
- Array is sorted -> duplicates sit next to each other.
- j = index of last unique element written; i scans ahead from 1.
- When nums[i] != nums[j] it is a new unique value -> write it at j+1, j++.
  Equal values are simply skipped (the empty if-block).
- Answer k = j + 1 (count of uniques). Empty array -> 0.
- Note: the public class is named `removeDuplicates` while the file is
  RemoveDuplicatesFromSortedArray.java (class/file name mismatch).
- Time: O(n), Space: O(1) in-place.
*/
// class Solution {
//     public int removeDuplicates(int[] nums) {
//          if (nums.length == 0) {
//             return 0;
//         }
//         int j=0;
        
//         for(int i=1 ; i<nums.length; i++){
//             if(nums[j] ==nums[i]){
//             } else{
//                 nums[j+1]=nums[i];
//                 j++;
//             }
//         }
//         return j+1;
//     }
// }
