package DSA.arrays;
public class FirstMissingPositive {
    /**
     * 
     * Given an unsorted integer array nums. Return the smallest positive integer that is not present in nums.

        You must implement an algorithm that runs in O(n) time and uses O(1) auxiliary space.

        

        Example 1:

        Input: nums = [1,2,0]
        Output: 3
        Explanation: The numbers in the range [1,2] are all in the array.


        Example 2:

        Input: nums = [3,4,-1,1]
        Output: 2
        Explanation: 1 is in the array but 2 is missing.
        


        Example 3:

        Input: nums = [7,8,9,11,12]
        Output: 1
        Explanation: The smallest positive integer 1 is missing.
     */
}





/*
NOTES & INTUITION (cycle sort / place each value at index value-1):
- Answer is always in 1..n+1, so only values in [1, n] matter; others are ignored.
- Swap nums[i] into its home index nums[i]-1 until the current slot holds an invalid value or
  the home already has the right value (`nums[nums[i]-1] != nums[i]` stops infinite loops on duplicates).
- Use `while`, not `if`: the value swapped in also needs to be placed.
- Second pass: first i with nums[i] != i+1 -> i+1 is missing; all fine -> n+1.
- Time: O(n) (each swap fixes one element), Space: O(1) - modifies input.
*/
// USE CYCLE SORT

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Place each number in its correct position if possible
        for (int i = 0; i < n; i++) {
            while (isValid(nums[i], n) && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        // Find the first number not in the correct position
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }

        return n + 1;
    }

    private boolean isValid(int num, int n) {
        return num > 0 && num <= n;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
