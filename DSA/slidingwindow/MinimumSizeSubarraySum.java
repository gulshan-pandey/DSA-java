package DSA.slidingwindow;
public class MinimumSizeSubarraySum {
    /*
    Given an array of positive integers nums and a positive integer target, return the minimal length of a 
subarray
    whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.

    

    Example 1:

    Input: target = 7, nums = [2,3,1,2,4,3]
    Output: 2
    Explanation: The subarray [4,3] has the minimal length under the problem constraint.



    Example 2:

    Input: target = 4, nums = [1,4,4]
    Output: 1



    Example 3:

    Input: target = 11, nums = [1,1,1,1,1,1,1,1]
    Output: 0
     * 
     */
}





//optimal

/*
NOTES & INTUITION (variable-size sliding window):
- All numbers are positive -> growing the window only increases sum, shrinking
  only decreases it. So expand r; while sum >= target, record length and shrink
  from l (try to get a shorter valid window).
- len == 0 is used as "no answer yet" sentinel (valid lengths are >= 1), so
  returning len directly gives 0 when no subarray works - no MAX_VALUE check needed.
- Each index enters and leaves the window at most once.
- Time: O(n), Space: O(1). (Only works because of positive numbers.)
*/
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int len=0;
        int sum=0;
        int l=0;
        for(int r=0; r<nums.length; r++){
            sum+=nums[r];
            while(sum>=target){
                if(len==0) len= r-l+1;
                else len= Math.min(len, r-l+1);
                sum-=nums[l];
                l++;
            }
        }
        return len;
    }
}




/*
NOTES & INTUITION (same sliding window, MAX_VALUE sentinel):
- Same expand-right / shrink-left window as above.
- len starts at Integer.MAX_VALUE so Math-min style update is simple; at the end
  convert MAX_VALUE -> 0 when no valid subarray exists.
- Time: O(n), Space: O(1). (Follow-up O(n log n): prefix sums + binary search.)
*/
// class Solution {
//     public int minSubArrayLen(int target, int[] nums) {
//         int len=Integer.MAX_VALUE;

//         int sum=0;
//         int l=0;
//         for(int r=0; r<nums.length; r++){
//             sum+=nums[r];
//             while(sum>=target){
//                 if(len> r-l+1) len =r-l+1;
//                 sum-=nums[l];
//                 l++;
//             }
//         }
//         return len== Integer.MAX_VALUE? 0: len;
//     }
// }
