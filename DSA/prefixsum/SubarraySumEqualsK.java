package DSA.prefixsum;

public class SubarraySumEqualsK {
    /*
     * Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.
     */

    //  examples

    // Input: nums = [1,1,1], k = 2
    // Output: 2


    // Input: nums = [1,2,3], k = 3
    // Output: 2
}





/*
NOTES & INTUITION (Brute force - all start points, running sum):
- Fix start i, extend end j and keep a running sum (no inner re-summing).
- Every time sum == k -> count++ (don't break: later zeros/negatives can
  bring the sum back to k).
- Time: O(n^2), Space: O(1).
*/
//brute force

// class Solution {
//     public int subarraySum(int[] nums, int k) {
//         int count = 0;

//         for (int i = 0; i < nums.length; i++) {
//             int sum = 0;
//             for (int j = i; j < nums.length; j++) {

//                 sum += nums[j];
//                 if (sum == k) {
//                     count++;

//                 }

//             }

//         }
//         return count;
//     }
// }




/*
NOTES & INTUITION (Prefix sum + HashMap of prefix-sum frequencies):
- sum(i+1..j) = prefix[j] - prefix[i] = k  ->  look for prefix[i] = sum - k.
- map stores how many times each prefix sum has appeared so far; add that
  frequency to count (several earlier starts can work).
- map.put(0, 1) seeds the empty prefix -> counts subarrays starting at index 0.
- Check map BEFORE inserting current sum (otherwise k = 0 would count empty).
- Sliding window doesn't work here because nums can be negative.
- Needs java.util Map/HashMap imports if uncommented.
- Time: O(n), Space: O(n).
*/
//optimized----The approach uses a cumulative sum and a hashmap to find subarrays that sum to ( k) by tracking the frequency of sums encountered so far and checking if the difference between the current sum and ( k ) has occurred before.

//APPRAOCH -- for subarray sum we use prefix sum and put the sum ,frequency into the map, but for subarray divisible by k we use to store the modulo into the map and its frequency!--- Remember that

// class Solution {
//     public int subarraySum(int[] nums, int k) {
//         int sum =0; 
//         int count =0;
//         Map<Integer,Integer> map = new HashMap<>();
//         map.put(0,1);

//         for(int i =0; i<nums.length; i++){
//             sum+=nums[i];

//             if(map.containsKey(sum-k)){
//                 count+= map.get(sum-k);      // // we are adding the number of occureneces of the sum which is present in the hashmap! <if there is multiple frequencies of the sum in the hashmap ,so will be the count increased by!>
//             }

//             map.put(sum,map.getOrDefault(sum,0)+1);
//         }
//         return count;
//     }

// }
