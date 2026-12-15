package DSA.slidingwindow;
public class MaxConsecutiveOnesIII {
   
    /*
     * Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.
     * 
     * 
     * Example 1:

        Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
        Output: 6
        Explanation: [1,1,1,0,0,1,1,1,1,1,1]
        Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.


        Example 2:

        Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
        Output: 10
        Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
        Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 
     */
}

/*
NOTES & INTUITION (Brute force - every start index):
- Reframe: "flip at most k zeros" == longest subarray with at most k zeros.
- For each i, extend j counting zeros; break as soon as zeros > k.
- Caveat: zeros is reset only on break. If the inner loop reaches the end
  without breaking, zeros carries into the next i. Harmless for the answer
  (that start already reached the end -> no later start can be longer), but
  cleaner to declare zeros inside the outer loop.
- Time: O(n^2), Space: O(1).
*/
// class Solution {        // brute force   near about O(n^2)
//     public int longestOnes(int[] nums, int k) {
//         int zeros =0;
//         int maxlen=0;
//         for(int i =0; i<nums.length; i++){
//             for(int j =i; j<nums.length;j++){
//                 if(nums[j]==0){
//                     zeros++;
//                 }
//                 if(zeros<=k){
//                     int len = j-i+1;
//                     maxlen =Math.max(len,maxlen);
//                 }else {

//                     zeros=0;
//                     break;
//                 }
//             }
//         }
//         return maxlen;
//     }
// }



/*
NOTES & INTUITION (Sliding window, at most k zeros):
- Window [left..right] is valid while it contains <= k zeros (those are the
  ones we "flip").
- Expand right; if zeros > k, move left forward (decrementing zeros when a 0
  leaves) until valid again; then record right - left + 1.
- k == 0 reduces to Max Consecutive Ones I.
- Time: O(n) (each index enters/leaves once), Space: O(1).
*/
class Solution {            // optimal approach  by using sliding window
    public int longestOnes(int[] nums, int k) {

        int left = 0,right = 0;
        int zeros = 0;
        int length = 0;
        while(right<nums.length){
            if (nums[right] == 0) {
                zeros++;
            }

            while (zeros > k) {
                if(nums[left]==0){
                    zeros--;
                }
                left++;
            }
                

         
                length = Math.max(length, right - left + 1);
                right++;
        }

        return length;
    }
}

