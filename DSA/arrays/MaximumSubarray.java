package DSA.arrays;

public class MaximumSubarray {
    

    /**
     * 
     * Given an integer array nums, find the subarray
       with the largest sum, and return its sum.


        Example 1:

        Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
        Output: 6
        Explanation: The subarray [4,-1,2,1] has the largest sum 6.


        Example 2:

        Input: nums = [1]
        Output: 1
        Explanation: The subarray [1] has the largest sum 1.


        Example 3:

        Input: nums = [5,4,-1,7,8]
        Output: 23
        Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.

     */
}

// greedy approach
/*
NOTES & INTUITION (Kadane's algorithm):
- currmax = best sum of a subarray that ENDS at index i.
- At each i: either extend the previous subarray (currmax + nums[i]) or start
  fresh at nums[i] -> whichever is larger. A negative running sum is never worth
  carrying forward.
- total = best currmax seen anywhere = answer.
- Initialize both with nums[0] (not 0) so all-negative arrays return the largest
  single element instead of 0.
- Time: O(n), Space: O(1).
*/

class Solution {
    public int maxSubArray(int[] nums) {
        int currmax = nums[0];
        int total = nums[0];

        for(int i =1; i<nums.length; i++){
            currmax= Math.max(currmax+nums[i], nums[i]);
            total = Math.max(total,currmax);
        }
        return total;
    }
}