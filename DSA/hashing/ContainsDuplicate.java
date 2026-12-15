package DSA.hashing;

public class ContainsDuplicate {
    /*
     * Input: nums = [1,2,3,1]
     *Output: true
     

      Example 2:

    Input: nums = [1,2,3,4]
    Output: false


    Example 3:

    Input: nums = [1,1,1,3,3,4,3,2,4,2]
    Output: true
     */
    
}

// by frequency map
/*
NOTES & INTUITION (HashMap counting):
- Count each number; the moment any count becomes > 1 -> duplicate -> return true.
- Works but a HashSet is enough (we only need "seen or not", not the count).
- Time: O(n) average, Space: O(n).
*/

// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         HashMap<Integer, Integer> frequencyMap = new HashMap<>();
//         for (int num : nums) {
//             frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//             if (frequencyMap.get(num) > 1) {
//                 return true; // Duplicate found
//             }
//         }
//         return false; // No duplicates
//     }
// }


// by sorting and comparing the adjacents
/*
NOTES & INTUITION (sort, then check neighbours):
- After sorting, equal values sit next to each other, so only adjacent pairs
  need checking.
- Modifies the input array (in-place sort).
- Time: O(n log n), Space: O(1) extra (ignoring sort's internal stack).
*/

// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         Arrays.sort(nums); // Sort the array
//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] == nums[i - 1]) {
//                 return true; // Duplicate found
//             }
//         }
//         return false; // No duplicates
//     }
// }



/*
NOTES & INTUITION (HashSet add() trick):
- set.add(x) returns false if x is already present -> duplicate found.
- Raw `HashSet` (no generics) and the unused `Boolean is` work but are sloppy;
  prefer HashSet<Integer> and `return false`.
- Time: O(n) average, Space: O(n).
*/
// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         HashSet set = new HashSet();
//         Boolean is = false;
//         for(int i =0; i<nums.length; i++){
//             if(!set.add(nums[i])){
//                 return true;
//             }
//         }
//         return is;
//     }
// }
