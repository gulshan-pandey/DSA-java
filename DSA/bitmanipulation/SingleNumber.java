package DSA.bitmanipulation;

public class SingleNumber {
    
}


//objective-- to find the non repeating unique number in the array


//optimal-- using xor operator-- it gives 1 if 2 bits are different , and gives 0 if 2 bits are same
// illustration

// [4, ...100
//  1, ...001
//  2, ...010
//  1, ...001
//  2, ...010
// ]

// by xoring all of them bit by bit we get the  unique non repeating number
// remember 0 ^ n = n      xor with any number with 0 is that number






/*
NOTES & INTUITION (XOR all numbers):
- a ^ a = 0 and a ^ 0 = a; XOR is commutative + associative, so order
  doesn't matter -> every pair cancels out and only the single number is left.
- Start value = 0 (identity for XOR).
- Works for negatives too (bitwise on all 32 bits).
- Time: O(n), Space: O(1) -> the expected optimal answer.
*/
// optimized

// class Solution {
//     public int singleNumber(int[] nums) {
           
//             int value = 0;     // as  n ^ 0 =n    {n= 1 or 0}
//            for(int i =0; i<nums.length;i++){
//             value = value ^ nums[i];
//            }
//            return value;
//     }
// }



/*
NOTES & INTUITION (HashSet add/remove toggle):
- First time a number is seen -> add; second time -> remove.
- Pairs disappear, so at the end the set holds only the single number.
- Label says hashmap but it actually uses a HashSet (needs java.util import).
- Time: O(n) average, Space: O(n).
*/
//hashmap approach

// class Solution {
//     public int singleNumber(int[] nums) {
           
//           HashSet<Integer> value = new HashSet<>();

//            for(int i =0; i<nums.length;i++){
//             if(value.contains(nums[i])){
//                 value.remove(nums[i]);
//             }else{
//                 value.add(nums[i]);
//             }

//            }
           
//            return value.iterator().next();
//     }
// }


/*
NOTES & INTUITION (Sort, then check pairs):
- After sorting, duplicates sit next to each other in pairs (i-1, i).
- Walk pairs with i += 2; first pair where nums[i] != nums[i-1] -> nums[i-1]
  is the single one.
- Edge cases handled first: length 1, and the single being the LAST element
  (the pair loop never reaches it).
- Modifies the input array; needs java.util.Arrays import.
- Time: O(n log n), Space: O(1) extra (ignoring sort).
*/
//another optimized but using sorting method approach

// class Solution {
//     public int singleNumber(int[] nums) {
       
//        Arrays.sort(nums);
//             if(nums.length==1){
//                 return nums[0];
//             }
//             if (nums[nums.length - 1] != nums[nums.length - 2]) {
//             return nums[nums.length - 1];
//         }
//         for(int i=1; i<nums.length-1; i+=2){
//             if(nums[i]!=nums[i-1]){
//              return nums[i-1];
//             }
//         }
//         return 0;
//     }

// }