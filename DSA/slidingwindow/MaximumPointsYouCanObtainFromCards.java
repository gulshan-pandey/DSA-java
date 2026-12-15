package DSA.slidingwindow;
public class MaximumPointsYouCanObtainFromCards {
    /*
     * Example 1
     * Input: cardPoints = [1,2,3,4,5,6,1], k = 3
     *Output: 12
     *Explanation: After the first step, your score will always be 1. However, choosing the rightmost card first will maximize your total score. The optimal strategy is to take the three cards on the right, giving a final score of 1 + 6 + 5 = 12.


     * Example 2
     * Input: cardPoints = [2,2,2], k = 2
     *Output: 4
     *Explanation: Regardless of which two cards you take, your score will always be 4.
     * 
     * 
     * Example 3
     * 
     * Input: cardPoints = [9,7,7,9,7,7,9], k = 7
     *Output: 55
     *Explanation: You have to take all the cards. Your score is the sum of points of all cards.
 
     * 
     */
}





/*
NOTES & INTUITION (take k from left, then swap one-by-one with right):
- Any valid pick = some i cards from the left + (k - i) cards from the right.
- Start with all k cards from the left (sum of first k). Then repeatedly drop the
  innermost left card (index j = k-1 down to 0) and add the next right card
  (rightind moving leftwards from n-1). This tries all k+1 splits.
- Track max after each swap; the initial "all left" case is covered by maxsum = sumLeft.
- k == n works too: swaps just rotate through the same total.
- Time: O(k), Space: O(1).
*/
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sumLeft=0;
        int maxsum=0;
        int rightind =cardPoints.length-1;

        for(int i =0; i<k; i++){
            sumLeft +=cardPoints[i];
        }
        maxsum = sumLeft;
        for(int j = k-1 ; j>=0;j--){
            sumLeft -= cardPoints[j];
            sumLeft+=cardPoints[rightind];
            rightind--;
            maxsum = Math.max(maxsum,sumLeft);
        }
        return maxsum;
    }
}




// Another Sliding window Approach
/*
NOTES & INTUITION (complement: min-sum window of size n-k):
- Taking k cards from the ends leaves a CONTIGUOUS middle block of n-k cards.
- So maximize picked sum = total - (minimum sum of any window of size n-k).
- Fixed-size sliding window: add nums[i], remove nums[i-size], track min.
- Edge: k == n -> size = 0, windowSum = 0, res = 0 -> answer = total. (The loop
  then does nums[i] - nums[i-0] = 0 each step, so it stays 0 - fine.)
- Time: O(n), Space: O(1). Note: O(n) vs O(k) for the left/right swap approach.
*/

// class Solution {
//     public int maxScore(int[] nums, int k) {
//         int sum = 0;
//         int size = nums.length - k;

//         for (int i : nums) {
//             sum += i;
//         }

//         int windowSum = 0;
//         for(int i =0; i<size; i++){
//             windowSum+=nums[i];
//         }
//         int res = windowSum;
//         for(int i = size; i < nums.length; i++) {
//             windowSum += nums[i]-nums[i-size];
//             res = Math.min(res,windowSum);
//         }
//         return sum-res;
//     }
// }
