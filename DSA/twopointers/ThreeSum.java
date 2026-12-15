package DSA.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    /**
     * Tutorial : https://www.youtube.com/watch?v=DhFh8Kw7ymk
     * 
     * 
     * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

        Notice that the solution set must not contain duplicate triplets.

        

        Example 1:

        Input: nums = [-1,0,1,2,-1,-4]
        Output: [[-1,-1,2],[-1,0,1]]
        Explanation: 
        nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
        nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
        nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
        The distinct triplets are [-1,0,1] and [-1,-1,2].
        Notice that the order of the output and the order of the triplets does not matter.
        Example 2:

        Input: nums = [0,1,1]
        Output: []
        Explanation: The only possible triplet does not sum up to 0.
        Example 3:

        Input: nums = [0,0,0]
        Output: [[0,0,0]]
        Explanation: The only possible triplet sums up to 0.
     * 
     */
}






// brute force  -- traverse to every possible element, and check the condition, then sort them, then add into set, return the arraylist of the set



/*
NOTES & INTUITION (Brute force - 3 nested loops + Set):
- Try every triplet i < j < k; if the sum is 0, sort the 3 numbers so that the
  same triplet in different order looks identical, then a Set removes duplicates.
- Return new ArrayList<>(set).
- Time: O(n^3) -> TLE, Space: O(number of unique triplets).
*/
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         int n = nums.length;
//         Set<List<Integer>> set = new HashSet<>();
//         for (int i = 0; i < n; i++) {
//             for (int j = i + 1; j < n; j++) {
//                 for (int k = j + 1; k < n; k++) {
//                     if (nums[i] + nums[j] + nums[k] == 0) {
//                         List<Integer> lis = new ArrayList<>();
//                         lis.add(nums[i]);
//                         lis.add(nums[j]);
//                         lis.add(nums[k]);
//                         // Sort the list to avoid duplicates
//                         Collections.sort(lis);              //  lis.sort(Integer::compareTo);
//                         set.add(lis);
//                     }
//                 }
//             }
//         }
//         return new ArrayList<>(set);
//     }
// }






// optimized brute force


/*
NOTES & INTUITION (Fix i + HashSet lookup for the third, i.e. 2-sum with hashing):
- For each i, scan j > i; the needed third = -(nums[i] + nums[j]).
- `sett` holds only numbers seen between i and j, so the third always comes from a
  different index (it's added AFTER the check -> nums[j] never pairs with itself).
- Sorted triplet + outer Set removes duplicate triplets.
- Time: O(n^2) (hash ops avg O(1)), Space: O(n) + result set.
*/
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         Set<List<Integer>> set = new HashSet<>();

//         for(int i = 0; i < nums.length; i++){
//             Set<Integer> sett = new HashSet<>();
//             for(int j = i + 1; j < nums.length; j++){
//                 int third = -(nums[i] + nums[j]);
//                 if(sett.contains(third)){
//                     // List<Integer> lis = Arrays.asList(nums[i], nums[j], third);
//                     List<Integer> lis = new ArrayList<>(List.of(nums[i], nums[j], third));
//                     Collections.sort(lis);
//                     set.add(lis);
//                 }
//                 sett.add(nums[j]);
//             }
//         }

//         return new ArrayList<>(set);
//     }
// }










/*
NOTES & INTUITION (Sort + two pointers + Set for dedup):
- After sorting, fix i and search j..k: sum < 0 -> j++ (need bigger),
  sum > 0 -> k-- (need smaller), sum == 0 -> record and move both.
- `nums[j++], nums[k--]` uses post-increment: values are read first, then pointers move.
- Duplicates are removed by the Set (lists are already in sorted order), not by
  skipping -> simpler but extra memory and some wasted work.
- Time: O(n^2), Space: O(number of unique triplets) for the Set.
*/
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {

//         Set<List<Integer>> set = new HashSet<>();

//         Arrays.sort(nums);

//         for(int i = 0; i < nums.length-1; i++) {
//             int j = i + 1;
//             int k = nums.length-1;

//             while(j<k) {
//                 int sum = nums[i] + nums[j] + nums[k];
//                 if(sum == 0) {
//                     set.add(Arrays.asList(nums[i],nums[j++],nums[k--]));
//                 }
//                 else if(sum<0) {
//                     j++;
//                 }
//                 else {
//                     k--;
//                 }
//             }
//         }

//         return new ArrayList<>(set);
        
//     }
// }








// most optimized


/*
NOTES & INTUITION (Sort + two pointers + skip duplicates, no Set):
- Sort, fix nums[i], then two pointers j = i+1, k = n-1 search for -nums[i].
- Dedup without a Set: skip i if nums[i] == nums[i-1]; after a match move j and k,
  then skip equal neighbours (nums[j]==nums[j-1], nums[k]==nums[k+1]).
- Possible early exit: if nums[i] > 0 break (all remaining numbers are positive).
- Time: O(n^2) (sort O(n log n) is dominated), Space: O(1) extra besides output.
*/
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
       List<List<Integer>> list = new ArrayList<>();

      for(int i=0; i<n; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;         // Skip same element to avoid duplicate triplets
            int j=i+1; 
            int k= n-1;
            while(j<k){
                int sum =nums[i] + nums[j] + nums[k];
                if(sum<0){
                    j++;
                }else if(sum>0){
                    k--;
                }else{
                    list.add(new ArrayList<Integer>(List.of(nums[i], nums[j], nums[k])));
                    j++;
                    k--;
                    while(j<k &&  nums[j]==nums[j-1]) j++;              // Skip same element to avoid duplicate triplets
                    while(k>j &&  nums[k]==nums[k+1]) k--;
                }
            }
      }
        return list;

    }
}
