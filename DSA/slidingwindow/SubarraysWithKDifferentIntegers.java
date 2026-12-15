package DSA.slidingwindow;

import java.util.HashMap;

public class SubarraysWithKDifferentIntegers {
    
    /*
     * Given an integer array nums and an integer k, return the number of good subarrays of nums.

        A good array is an array where the number of different integers in that array is exactly k.

        For example, [1,2,3,1,2] has 3 different integers: 1, 2, and 3.


        
        Example 1:

        Input: nums = [1,2,1,2,3], k = 2
        Output: 7
        Explanation: Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]


        Example 2:

        Input: nums = [1,2,1,3,4], k = 3
        Output: 3
        Explanation: Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].
     */
}







/*
NOTES & INTUITION (Brute force with a HashSet per start index):
- For each start i, extend j and add nums[j] to a set; set.size() == number
  of distinct values in nums[i..j]. Count when it equals k.
- Could break early once size > k (it only grows).
- Needs java.util.HashSet import if uncommented (file imports only HashMap).
- Time: O(n^2), Space: O(n) -> TLE.
*/
// class Solution {        //brute force (generate all the possible subarrays)--> TLE
//     public int subarraysWithKDistinct(int[] nums, int k) {
//         int count=0;
//         for(int i=0; i<nums.length;i++){
//             HashSet<Integer> st =new HashSet<>();
//             for(int j=i;j<nums.length;j++){
//                 st.add(nums[j]);
//                 if(st.size()==k){
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
// }







// the idea behind this approach is to use two ptr ans sliding window for the problem where we need to find all the subarrays with subarrays <=k ... then my modifying the solution to  calculate the function for  {subarrays<=k - subarrays<=k-1} by returning this function.


/*
NOTES & INTUITION (exactly(k) = atMost(k) - atMost(k-1)):
- "Exactly k" is hard for sliding window (not monotonic), but "at most k"
  is easy: expand end, shrink left while map.size() > k.
- For each end, every start in [left..end] is valid -> count += end-left+1.
- Subtracting atMost(k-1) leaves only windows with exactly k distinct.
- HashMap value = frequency; remove the key when it hits 0 so size() is
  the distinct count. `if(k<0) return 0` guards k-1 when k = 0.
- Same trick works for "count subarrays with exactly k odd numbers / sum k" (binary).
- Time: O(n) (two passes), Space: O(k).
*/
// class Solution {       
//     public int subarraysWithKDistinct(int[] nums, int k) {


//         return fun(nums,k) -fun(nums,k-1);

//     }

//     public int fun(int[] nums, int k) {

//         HashMap<Integer,Integer> map = new HashMap<>();
//         int left=0;
//         int count=0;

//         if(k<0) return 0;
//         for(int end =0; end<nums.length;end++){
//             map.put(nums[end],map.getOrDefault(nums[end],0)+1);
            
//             while(map.size()>k){
//                 //shrink the window
//                 map.put(nums[left],map.get(nums[left])-1);
//                 if(map.get(nums[left])==0){
//                     map.remove(nums[left]);
//                 }
//                 left++;
//             }
           
//                 count+=(end-left+1);
            

//         }

//         return count;
//     }
// }





/*
NOTES & INTUITION (One pass: window [i..j] + iMost = leftmost valid start):
- Map holds counts for window [i..j]. If distinct > k, shrink from i and
  set iMost = i (new leftmost start that keeps exactly k distinct).
- Then push i right while nums[i] occurs more than once in the window:
  dropping a duplicate keeps the distinct count the same. Now i is the
  RIGHTMOST start that still has k distinct.
- Every start in [iMost..i] gives exactly k distinct for this j
  -> count += i - iMost + 1 (only when map.size() == k).
- iMost stays put while i moves for duplicates - that's the key trick.
- Time: O(n) (i and j only move forward), Space: O(k).
*/
//tricky approach------> most optimal------(codeWitMik Approach2)


class Solution {       
    public int subarraysWithKDistinct(int[] nums, int k) {       
           int n = nums.length;
           int i =0;
           int j=0;
           int iMost=0;
           int count=0;
           HashMap<Integer,Integer> map = new HashMap<>();
   
   
           while(j<n){
               map.put(nums[j],map.getOrDefault(nums[j], 0) + 1);
   
               while(map.size()>k){
                   map.put(nums[i],map.get(nums[i])-1);
                   if(map.get(nums[i])==0){
                       map.remove(nums[i]);
                   }
                   i++;
                   iMost =i;
               }
   
               while(map.get(nums[i]) > 1) {
                   map.put(nums[i], map.get(nums[i]) - 1);
                   i++;
               }
               
   
               if(map.size()==k){
                   count+= i-iMost+1;
               }
   
   
               j++;
           }
   
           return count;
       }
   }