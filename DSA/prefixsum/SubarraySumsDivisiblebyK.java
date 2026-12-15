package DSA.prefixsum;

public class SubarraySumsDivisiblebyK {
    
    /*
     * Given an integer array nums and an integer k, return the number of non-empty subarrays that have a sum divisible by k.
     * 
     * Input: nums = [4,5,0,-2,-3,1], k = 5
     * Output: 7
     * Explanation: There are 7 subarrays with a sum divisible by k = 5:  
     * [4, 5, 0, -2, -3, 1], [5], [5, 0], [5, 0, -2, -3], [0], [0, -2, -3], [-2, -3]

     * 
     * 
     * Input: nums = [5], k = 9
     * Output: 0
     */
}






/*
NOTES & INTUITION (Brute force - every subarray sum):
- Fix i, extend j with a running sum, count when sum % k == 0.
- Negative sums are fine here: e.g. -5 % 5 == 0 in Java.
- Time: O(n^2) -> TLE for n = 3*10^4, Space: O(1).
*/
// class Solution {             // brute force --- exceeds time
//     public int subarraysDivByK(int[] nums, int k) {
//         int count=0;
//         for(int i =0; i<nums.length; i++){
//             int sum =0;
//             for(int j =i; j<nums.length; j++){
//                 sum+= nums[j];
//                 if(sum%k==0){
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
// }



/* Approach: is to take a (modulo, frequency)map, and make the prefix sum form the start and find the modulo with k at every iteration , save in the hashmap as the key and its frequency as the value, 
    on another occurrence of that modulo, add the existing value of the key tot he count, and return the count
    */



/*
NOTES & INTUITION (Prefix sum remainders + HashMap of frequencies):
- (prefix[j] - prefix[i]) % k == 0  <=>  prefix[j] % k == prefix[i] % k.
  So two prefixes with the same remainder form a divisible subarray.
- map.put(0, 1): empty prefix, so prefixes already divisible by k count.
- Java % can be negative (-2 % 5 == -2) -> add k to normalize to [0, k-1];
  otherwise -2 and 3 would wrongly be treated as different remainders.
- Since keys are 0..k-1, an int[k] array can replace the HashMap.
- Time: O(n), Space: O(k).
*/
// class Solution {                     // optimized
//     public int subarraysDivByK(int[] nums, int k) {
        
//         Map <Integer, Integer> map = new HashMap<>();
//         map.put(0,1);
//         int sum =0;
//         int rem =0;
//         int count =0;
//         for(int i =0; i< nums.length; i++){
//             sum+= nums[i];
//             rem = sum%k;
//             if(rem<0){
//                 rem+=k;
//             }
//             if(map.containsKey(rem)){
//                 count+=map.get(rem);
//                 map.put(rem,map.get(rem)+1);
//             }else map.put(rem, 1);
//         }
//         return count;
//     }
// }
