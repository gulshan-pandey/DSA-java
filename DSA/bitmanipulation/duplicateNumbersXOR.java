package DSA.bitmanipulation;

public class duplicateNumbersXOR {
    
//     You are given an array nums, where each number in the array appears either once or twice.
// Return the bitwise XOR of all the numbers that appear twice in the array, or 0 if no number appears twice.

//  
}




/*
NOTES & INTUITION (HashSet to detect the second occurrence):
- set.add() returns false when the number was already seen -> it's a duplicate,
  so XOR it into ans (each duplicate appears exactly twice -> XORed once).
- ans starts at 0, and x ^ 0 = x, so "no duplicates" naturally returns 0.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int duplicateNumbersXOR(int[] nums) {
        
//         Set<Integer> set = new HashSet<>();
//         int ans =0;
//         for(int i =0; i<nums.length; i++){
//             if(!set.add(nums[i])){
//                 ans= (ans ^ nums[i]);
//             }
//         }
//         return ans;
//     }
// }





/*
NOTES & INTUITION (Sort + compare neighbours):
- After sorting, duplicates sit next to each other: nums[i] == nums[i-1].
- XOR it in, then the extra i++ skips past the pair (safe since a number appears
  at most twice). The length == 1 check is optional (loop wouldn't run anyway).
- Mutates the input array.
- Time: O(n log n), Space: O(1) extra (O(log n) for sort).
*/
// class Solution {
//     public int duplicateNumbersXOR(int[] nums) {
//         Arrays.sort(nums);
//         int ans = 0;
      
//         if (nums.length == 1) {
//             return 0;
//         }
      
//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] == nums[i - 1]) {
//                 ans ^= nums[i];
//                 i++;
//             }
//         }
        
//         return ans;
//     }
// }
