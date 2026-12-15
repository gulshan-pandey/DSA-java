package DSA.bitmanipulation;

public class FindTheXOROfNumbersWhichAppearTwice {
    /*
        You are given an array nums, where each number in the array appears either once or twice.
        
        Return the bitwise XOR of all the numbers that appear twice in the array, or 0 if no number appears twice.
        
         
        
        Example 1:
        
        Input: nums = [1,2,1,3]
        
        Output: 1
        
        Explanation:
        
        The only number that appears twice in nums is 1.


        
        
        Example 2:
        
        Input: nums = [1,2,3]
        
        Output: 0
        
        Explanation:
        
        No number appears twice in nums.


        
        
        Example 3:
        
        Input: nums = [1,2,2,1]
        
        Output: 3
        
        Explanation:
        
        Numbers 1 and 2 appeared twice. 1 XOR 2 == 3.
    */
}


/*
NOTES & INTUITION (HashSet + list of duplicates):
- First time a number is seen -> add to set; seen again -> it is a duplicate, store in list.
- XOR all duplicates together; 0 if the list is empty (XOR identity is 0 anyway).
- Note: raw types `Set set = new HashSet()` compile with warnings; imports are needed.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int duplicateNumbersXOR(int[] nums) {
//         Set set = new HashSet();
//         int ans = 0;
//         List <Integer>arr = new ArrayList<>();
//         for (int i = 0; i < nums.length; i++) {
//             if (set.contains(nums[i])) {
//                 arr.add(nums[i]);
//             } else
//                 set.add(nums[i]);
//         }
//         if (arr.size() == 0) {
//             return 0;
//         } else {
//             for (int a : arr) {
//                 ans = (ans ^ a);
//             }
//             return ans;
//         }
//     }
// }





// short solution

/*
NOTES & INTUITION (set.add() return value trick):
- set.add(x) returns false if x was already present -> that means x is a duplicate.
- XOR it into ans directly, no extra list. ans starts at 0, so "no duplicates" -> 0.
- Alternative O(1)-space idea: values are small (1..50), a bitmask/boolean array also works.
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
