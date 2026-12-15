package DSA.slidingwindow;

public class LongestSubarrayOf1sAfterDeletingOneElement {
    /**
     * 
     * Given a binary array nums, you should delete one element from it.

        Return the size of the longest non-empty subarray containing only 1's in the resulting array. Return 0 if there is no such subarray.

        

        Example 1:

        Input: nums = [1,1,0,1]
        Output: 3
        Explanation: After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.



        Example 2:

        Input: nums = [0,1,1,1,0,1,1,0,1]
        Output: 5
        Explanation: After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].



        Example 3:

        Input: nums = [1,1,1]
        Output: 2
        Explanation: You must delete one element.
     */

}



/*
NOTES & INTUITION (Sliding window with at most one zero, counting ones):
- Reframe: longest window containing at most ONE zero; deleting that zero (or
  any element if there is none) leaves (windowLen - 1) ones.
- zeros in window = (r - l + 1) - ones; shrink while that is > 1.
- Answer uses r - l (= windowLen - 1) because exactly one element must be
  deleted -> all-ones array [1,1,1] correctly gives 2, all zeros gives 0.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int longestSubarray(int[] nums) {
        int ones =0;
        int maxlen =0;
        int l =0;
        int r = 0;
        for(; r<nums.length; r++){
            if(nums[r]==1) ones++;

            while(r-l+1-ones>1){
                if(nums[l]==1) ones--;
                l++;
            }

            maxlen= Math.max(maxlen, r-l);
        }
        return maxlen;
    }
}




// MOre Optimised


/*
NOTES & INTUITION (Sliding window counting zeros directly):
- Same idea, but track zeroCount explicitly: while zeroCount > 1, move i and
  decrement when nums[i] was 0.
- result = j - i (window length minus the one deleted element).
- Not asymptotically better than the version above - just a more direct
  condition. Time: O(n), Space: O(1).
*/
// class Solution {
//     public int longestSubarray(int[] nums) {

//         int n = nums.length;
//         int zeroCount = 0;
//         int result = 0;
//         int i = 0;
//         int j = 0;

//         while (j < n) {

//             if (nums[j] == 0) {
//                 zeroCount++;
//             }

//             while (zeroCount > 1) {

//                 if (nums[i] == 0) {
//                     zeroCount--;
//                 }
//                 i++;
//             }
//             result = Math.max(result, j - i);
//             j++;
//         }

//         return result;
//     }
// }