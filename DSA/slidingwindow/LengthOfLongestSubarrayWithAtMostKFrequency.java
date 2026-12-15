package DSA.slidingwindow;

import java.util.HashMap;

public class LengthOfLongestSubarrayWithAtMostKFrequency {
    
    /*
     * You are given an integer array nums and an integer k.

        The frequency of an element x is the number of times it occurs in an array.

        An array is called good if the frequency of each element in this array is less than or equal to k.

        Return the length of the longest good subarray of nums.
            

            Example 1:

            Input: nums = [1,2,3,1,2,3,1,2], k = 2
            Output: 6
            Explanation: The longest possible good subarray is [1,2,3,1,2,3] since the values 1, 2, and 3 occur at most twice in this subarray. Note that the subarrays [2,3,1,2,3,1] and [3,1,2,3,1,2] are also good.
            It can be shown that there are no good subarrays with length more than 6.


            Example 2:

            Input: nums = [1,2,1,2,1,2,1,2], k = 1
            Output: 2
            Explanation: The longest possible good subarray is [1,2] since the values 1 and 2 occur at most once in this subarray. Note that the subarray [2,1] is also good.
            It can be shown that there are no good subarrays with length more than 2.

            
            Example 3:

            Input: nums = [5,5,5,5,5,5,5], k = 4
            Output: 4
            Explanation: The longest possible good subarray is [5,5,5,5] since the value 5 occurs 4 times in this subarray.
            It can be shown that there are no good subarrays with length more than 4.
     * 
     */
}






/*
NOTES & INTUITION (Sliding window + HashMap frequency):
- Expand r and add nums[r] to the freq map. Window is "good" if every freq <= k.
- Only nums[r]'s count just increased, so only it can break the rule -> shrink
  from the left (decrement nums[l], l++) until freq(nums[r]) <= k again.
- After fixing, the window [l, r] is valid -> maxlen = max(maxlen, r - l + 1).
- Removing zero-count keys (commented line) is optional; zeros don't hurt.
- Time: O(n) (each index enters/leaves once), Space: O(n) distinct values.
*/
class Solution {
    public int maxSubarrayLength(int[] nums, int k) { 
        var map = new HashMap<Integer,Integer>();
        int  l=0; 
        int maxlen=0;

        for(int r =0; r<nums.length; r++){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            while(map.get(nums[r])>k){
                map.put(nums[l],map.get(nums[l])-1);
                // if(map.get(nums[l])==0) map.remove(nums[l]);
                l++;
            }
            maxlen= Math.max(maxlen,r-l+1);

        }
        return maxlen;
    }
}

