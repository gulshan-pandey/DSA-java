package DSA.hashing;

public class twoSum {
    
}

//optimal

/*
NOTES & INTUITION (One-pass HashMap value -> index):
- For each nums[i], the partner needed is target - nums[i]; if it's already in the
  map, we found the pair (earlier index from the map, current index i).
- Check BEFORE putting nums[i] -> an element is never paired with itself.
- NOTE: won't compile as written - nums.length() should be nums.length,
  map.value(...) should be map.get(...), missing ';' after the array literal,
  and Map/HashMap imports are missing.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         Map<Integer,Integer> map = new HashMap<>();
//         for(int i =0; i<nums.length(); i++){
//             if(map.containsKey(target - nums[i])){
//                 int[] arr = {i,map.value(target - nums[i])}
//                 return arr;
//             }

//         map.put(nums[i],i);
//         }
//         return null;
//     }
// }



//brute force


/*
NOTES & INTUITION (Brute force - check every pair):
- Two loops, j starts at i+1 so the same index is never used twice and each
  pair is checked once.
- Returns null if no pair (problem guarantees exactly one answer).
- Time: O(n^2), Space: O(1).
*/
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
        
//         // Iterate through the array
//         for (int i = 0; i < nums.length; i++) {
//            for(int j=i+1;j<nums.length; j++){
//                 if(nums[i] + nums[j]== target){
//                     int[] arr = {i,j};
//                     return arr;
//                 }
//            }
//         }
//          return null;
//         }
// }
        
       
     



