package DSA.arrays;

public class RemoveOneElementToMakeTheArrayStrictlyIncreasing {
    /*
     * Given a 0-indexed integer array nums, return true if it can be made strictly increasing after removing exactly one element, or false otherwise. If the array is already strictly increasing, return true.

        The array nums is strictly increasing if nums[i - 1] < nums[i] for each index (1 <= i < nums.length).

        

        Example 1:

        Input: nums = [1,2,10,5,7]
        Output: true
        Explanation: By removing 10 at index 2 from nums, it becomes [1,2,5,7].
        [1,2,5,7] is strictly increasing, so return true.



        Example 2:

        Input: nums = [2,3,1,2]
        Output: false
        Explanation:
        [3,1,2] is the result of removing the element at index 0.
        [2,1,2] is the result of removing the element at index 1.
        [2,3,2] is the result of removing the element at index 2.
        [2,3,1] is the result of removing the element at index 3.
        No resulting array is strictly increasing, so return false.



        Example 3:

        Input: nums = [1,1,1]
        Output: false
        Explanation: The result of removing any element is [1,1].
        [1,1] is not strictly increasing, so return false.
     */
}




/*
NOTES & INTUITION (count violations, greedy fix-up):
- Every place where nums[i-1] >= nums[i] is a "drop"; more than one drop means
  removing one element can't fix it -> return count < 2.
- On a drop we must pretend to delete either nums[i-1] or nums[i]:
  * if nums[i-2] >= nums[i], deleting nums[i-1] wouldn't help, so "delete"
    nums[i] by setting nums[i] = nums[i-1] (keeps later comparisons honest).
  * else deleting nums[i-1] is better (keeps the smaller value), nothing to do.
- e.g. [2,3,1,2]: drop at 1, nums[0]=2>=1 -> nums[2]=3, then 3>=2 -> 2nd drop.
- Note: it mutates the input array.
- Time: O(n), Space: O(1).
*/
class Solution {
    public boolean canBeIncreasing(int[] nums) {
        int count = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[i-1] >= nums[i]){
                count++;
                if(i>1 && nums[i-2] >=nums[i]){
                    nums[i] = nums[i-1];
                }
            }
        }
        return count<2;
    }
}

