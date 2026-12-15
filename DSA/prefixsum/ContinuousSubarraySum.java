package DSA.prefixsum;

public class ContinuousSubarraySum {
    /*
     * Given an integer array nums and an integer k, return true if nums has a good subarray or false otherwise.
     * A good subarray is a subarray where:
     * its length is at least two, and
     * the sum of the elements of the subarray is a multiple of k.
     * 
     */

}

/*
NOTES & INTUITION (Brute force - all subarrays):
- Fix start i, extend end j, keep a running sum; `count` tracks subarray length.
- As soon as sum % k == 0 with length >= 2 -> return true.
- Simple and correct, but O(n^2) -> likely TLE for n up to 1e5.
- Time: O(n^2), Space: O(1).
*/
// class Solution {         // brute force
//     public boolean checkSubarraySum(int[] nums, int k) {

//         for(int i =0; i<nums.length;i++){
//             int sum=0;
//             int count =0;
//             for(int j =i; j<nums.length;j++){
//                 sum+=nums[j];
//                 count++;
//                 if(sum%k==0 && (count>1)){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
// }




// just a little maths!!!!
/*
NOTES & INTUITION (Prefix sum % k + HashMap of first index):
- If prefix[i] % k == prefix[j] % k then sum(j+1..i) is a multiple of k.
- Map stores remainder -> FIRST index it was seen (only put when absent, so
  the subarray found is the longest possible for that remainder).
- map.put(0, -1) handles subarrays starting at index 0.
- Length check: i - map.get(rem) >= 2.
- Caveat: no fix for negative remainders (fine here since nums >= 0).
- Time: O(n), Space: O(min(n, k)).
*/

// class Solution {                     
//     public boolean checkSubarraySum(int[] nums, int k) {
//         Map<Integer, Integer> map = new HashMap<>();
//         map.put(0,-1);
//         int sum=0;
//         int length =0;
//         for(int i =0; i<nums.length;i++){
//             sum+=nums[i];
            
//             if(map.containsKey(sum%k)){
//                 length = Math.max(length,i-map.get(sum%k));
//                 if(length>=2){
//                     return true;
//                 }
//             }else{
//                 map.put(sum%k,i);
//             }
//         }
            
//         return false;
//     }
// }






//most optimized
/*
NOTES & INTUITION (Prefix remainder, cleaner version):
- Same math: equal prefix remainders at j < i -> nums[j+1..i] sum % k == 0.
- Store only the earliest index per remainder; never overwrite it.
- `if (remainder < 0) remainder += k` keeps remainders in [0, k-1] for
  negative inputs (Java % can be negative).
- i - prevIndex > 1 ensures subarray length >= 2.
- Edge: [0,0] with any k -> true via map(0,-1) at i = 1.
- Time: O(n), Space: O(min(n, k)).
*/

// class Solution {
//     public boolean checkSubarraySum(int[] nums, int k) { 
//         Map<Integer, Integer> map = new HashMap<>();
//         map.put(0, -1); 
//         int sum = 0;
        
//         for (int i = 0; i < nums.length; i++) {
//             sum += nums[i];
//             int remainder = sum % k;
            
//             // Handle negative remainders
//             if (remainder < 0) {
//                 remainder += k;
//             }
            
//             if (map.containsKey(remainder)) {
//                 int prevIndex = map.get(remainder);
//                 if (i - prevIndex > 1) {
//                     return true;
//                 }
//             } else {
//                 map.put(remainder, i);
//             }
//         }
        
//         return false;
//     }
// }