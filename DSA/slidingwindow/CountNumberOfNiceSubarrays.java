package DSA.slidingwindow;

public class CountNumberOfNiceSubarrays {
    
    /*
     * 
     * Given an array of integers nums and an integer k. A continuous subarray is called nice if there are k odd numbers on it.

        Return the number of nice sub-arrays.

        

        Example 1:

        Input: nums = [1,1,2,1,1], k = 3
        Output: 2
        Explanation: The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].
        Example 2:

        Input: nums = [2,4,6], k = 1
        Output: 0
        Explanation: There are no odd numbers in the array.
        Example 3:

        Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
        Output: 16
     */
}





/*
NOTES & INTUITION (Sliding window + count leading evens):
- Keep window with at most k odds (shrink left while oddCount > k).
- When oddCount == k, any start from `left` up to the first odd in the window
  gives a nice subarray ending at right -> add (evens before first odd + 1).
- tempLeft re-scans the leading evens for every right, so worst case is
  O(n^2) (e.g. many evens at the start); a stored "prefix even count" or
  atMost(k) - atMost(k-1) trick makes it strictly O(n).
- Time: O(n) typical / O(n^2) worst, Space: O(1).
*/
// class Solution {    // sliding window approach (most efficient).
//     public int numberOfSubarrays(int[] nums, int k) {
//         int count = 0;
//         int left = 0;
//         int oddCount = 0;

//         for (int right = 0; right < nums.length; right++) {
//             if (nums[right] % 2 != 0) {
//                 oddCount++;
//             }

//             while (oddCount > k) {
//                 if (nums[left] % 2 != 0) {
//                     oddCount--;
//                 }
//                 left++;
//             }

//             if (oddCount == k) {
//                 int tempLeft = left;
//                 while (tempLeft <= right && nums[tempLeft] % 2 == 0) {
//                     tempLeft++;
//                 }
//                 count += (tempLeft - left + 1);
//             }
//         }

//         return count;
//     }
// }



//prifix sum approach
/*
NOTES & INTUITION (Prefix count of odds + HashMap, like Subarray Sum = K):
- Turn each num into 1 if odd, 0 if even (num % 2) -> odds = prefix sum.
- Subarray (j, i] is nice if odds_i - odds_j == k, so add how many earlier
  prefixes had value odds - k.
- map.put(0, 1): empty prefix, for subarrays starting at index 0.
- Query the map BEFORE inserting the current prefix.
- Time: O(n), Space: O(n).
*/

// class Solution {
//     public int numberOfSubarrays(int[] nums, int k) {
//         int count = 0;
//         int odds = 0;
//         HashMap<Integer, Integer> map = new HashMap<>();
//         map.put(0, 1);

//         for (int num : nums) {
//             odds+=num%2;        //number of odds

//             count+=map.getOrDefault(odds-k,0);
        
//             map.put(odds,map.getOrDefault(odds,0)+1);

           
//         }

//         return count;
//     }
// }


//example
/*
1,1,2,1,1  --> og array
1,2,2,3,4  --> count of odds
*/ 









// array approach same as hashmap approach
/*
NOTES & INTUITION (Prefix counts stored in an array):
- Same as the HashMap version, but prefix odd count is in [0, n], so an
  int[n + 1] works as a frequency table (faster, no hashing).
- prefix[0] = 1 for the empty prefix; check odds >= k to avoid a negative index.
- Time: O(n), Space: O(n).
*/


// class Solution {
//     public int numberOfSubarrays(int[] nums, int k) {
//         int count = 0;
//         int odds = 0;
//         int[] prefix = new int[nums.length + 1];
//         prefix[0] = 1;
 
//         for (int num : nums) {
//             odds += num % 2;
//             if (odds >= k) {
//                 count += prefix[odds - k];
//             }
//             prefix[odds]++;
//         }
 
//         return count;
//     }
//  }
 
 