package DSA.arrays;

public class MissingNumbers {
    /*
     * Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
     * 
     * Input: nums = [3,0,1]
     * Output: 2
     * 
     * Input: nums = [0,1]
     * Output: 2
     * 
     * Input: nums = [9,6,4,2,3,5,7,0,1]
     * Output: 8
     */
    
}





/*
NOTES & INTUITION (HashSet lookup):
- Put all numbers in a set, then check 0..n (note <= nums.length, since range is
  [0, n]) and return the first one not in the set.
- return -1 is unreachable for valid input.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int missingNumber(int[] nums) {
//         HashSet<Integer> set = new HashSet<>();
//         for(int i=0; i<nums.length ; i++){
//             set.add(nums[i]);
            
//         }
//         for(int i=0; i<=nums.length ; i++){
            
//             if(!set.contains(i)){
//                 return i;
//             }
//         }
//           return -1;
//     }
// }



//optimized
/*
NOTES & INTUITION (presence array of size n+1):
- arr has n+1 slots for values 0..n, filled with -1 ("not seen").
- arr[nums[i]] = nums[i] marks each present value; the index still -1 is missing.
- Uses -1 (not 0) as the marker because 0 is a valid value.
- Faster than HashSet in practice but still O(n) space.
- Time: O(n), Space: O(n). Better O(1) space: sum formula n*(n+1)/2 - sum(nums),
  or XOR of all indices 0..n with all values.
*/

// class Solution {
//     public int missingNumber(int[] nums) {
//         int[] arr=new int[nums.length+1];
//         Arrays.fill(arr,-1);             //filled the whole array with -1 at each index of vector
//         for(int i=0;i<nums.length;i++){
//             arr[nums[i]]=nums[i];           //nums's same valued index contains the same value in the array
//         }
//         for(int i=0;i<nums.length+1;i++){
//             if(arr[i]==-1){                 // now checking which index is left with -1 and return that index
//                 return i;
//             }
//         }
//         return -1;
        
//     }
// }