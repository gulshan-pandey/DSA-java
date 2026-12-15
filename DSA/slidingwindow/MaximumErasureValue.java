package DSA.slidingwindow;

import java.util.HashMap;

public class MaximumErasureValue {
    
    /*
     * You are given an array of positive integers nums and want to erase a subarray containing unique elements. The score you get by erasing the subarray is equal to the sum of its elements.

        Return the maximum score you can get by erasing exactly one subarray.
     * 
     * 
     * 
     * Example 1:

        Input: nums = [4,2,4,5,6]
        Output: 17
        Explanation: The optimal subarray here is [2,4,5,6].



        Example 2:

        Input: nums = [5,2,1,2,5,2,1,2,5]
        Output: 8
        Explanation: The optimal subarray here is [5,2,1] or [1,2,5].
 
     */
}



//hashmap approach

/*
NOTES & INTUITION (Sliding window + HashMap value -> last index):
- Problem = max-sum subarray with all unique elements (all values positive,
  so a bigger unique window is always at least as good).
- map only holds elements of the current window. On a duplicate, jump l to
  (its index + 1), subtracting and removing every element we skip.
- Then add nums[r] (index + sum) and update the max.
- Each element is removed at most once -> Time: O(n), Space: O(n).
- Could also use a prefix-sum array to get window sums without the loop.
*/
class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int maxsum =0;
        int currsum=0;
        int l =0;
        HashMap <Integer,Integer> map = new HashMap<>();
        
        for(int r =0; r<nums.length;r++){
            int temp = nums[r];
            if(map.containsKey(temp)){
                int newl=map.get(temp)+1;
               
                    for (int i = l; i < newl; i++) {
                    currsum -= nums[i];
                    map.remove(nums[i]);
                }
                l=newl;
                }
                
            
            map.put(temp,r);
            currsum += temp; 
            maxsum=Math.max(currsum,maxsum);
        }
        return maxsum;
}
}




//hashset approach


/*
NOTES & INTUITION (Sliding window + HashSet):
- Same as "longest substring without repeating chars" but maximize SUM.
- While nums[r] already in set, remove nums[l] from set and sum, l++.
- Then add nums[r], update maxSum.
- Needs Set/HashSet imports.
- Time: O(n) (each element added/removed once), Space: O(n).
*/
// class Solution {
//     public int maximumUniqueSubarray(int[] nums) {
//         Set<Integer> set = new HashSet<>();
//         int maxSum = 0;
//         int currentSum = 0;
//         int l = 0;

//         for (int r = 0; r < nums.length; r++) {
//             while (set.contains(nums[r])) {
//                 set.remove(nums[l]);
//                 currentSum -= nums[l];
//                 l++;
//             }
//             set.add(nums[r]);
//             currentSum += nums[r];
//             maxSum = Math.max(maxSum, currentSum);
//         }

//         return maxSum;
//     }
// }
