package DSA.twopointers;

public class RemoveElement {
    
    /*
     * 
     * Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.

        Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:

        Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.
        Return k
        
        
        Example 1:

        Input: nums = [3,2,2,3], val = 3
        Output: 2, nums = [2,2,_,_]
        Explanation: Your function should return k = 2, with the first two elements of nums being 2.
        It does not matter what you leave beyond the returned k (hence they are underscores).


        Example 2:

        Input: nums = [0,1,2,2,3,0,4,2], val = 2
        Output: 5, nums = [0,1,4,0,3,_,_,_]
        Explanation: Your function should return k = 5, with the first five elements of nums containing 0, 0, 1, 3, and 4.
        Note that the five elements can be returned in any order.
        It does not matter what you leave beyond the returned k (hence they are underscores).
     */
}


/*
NOTES & INTUITION (two pointers, write index):
- `count` is both the number of kept elements and the next write position.
- Scan with i; whenever nums[i] != val copy it to nums[count] and count++.
  Elements equal to val are just skipped and get overwritten later.
- Keeps the relative order of kept elements; anything after index k is junk.
- Time: O(n), Space: O(1) in-place.
*/
class Solution {
    public int removeElement(int[] nums, int val) {
        int count = 0; // Count of elements not equal to val
        
        for (int i = 0; i < nums.length; i++) {
           if(nums[i]!=val){
            nums[count]= nums[i];
            count++;
           }
        }
        
        return count; 
    }
}


/*
NOTES & INTUITION (same approach, compact):
- Identical logic; `nums[count++] = nums[i]` writes first, then increments
  (post-increment), so it is the same as the two-line version above.
- Alternative when order doesn't matter: swap val with the last element and
  shrink n - fewer writes when val is rare.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int removeElement(int[] nums, int val) {
//         int count = 0; // Count of elements not equal to val
        
//         for (int i = 0; i < nums.length; i++) {
//            if(nums[i]!=val){
//             nums[count++]= nums[i];
//            }
//         }
        
//         return count; 
//     }
// }