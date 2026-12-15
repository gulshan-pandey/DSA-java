package DSA.hashing;

import java.util.HashMap;

public class ContainsDuplicateII {
    /**
     * 
     * Given an integer array nums and an integer k, return true if there are two distinct indices i and j in the array such that nums[i] == nums[j] and abs(i - j) <= k.

        

        Example 1:

        Input: nums = [1,2,3,1], k = 3
        Output: true
        Example 2:

        Input: nums = [1,0,1,1], k = 1
        Output: true
        Example 3:

        Input: nums = [1,2,3,1,2,3], k = 2
        Output: false
     */
}


/*
NOTES & INTUITION (HashMap value -> last seen index):
- For each nums[i], only the MOST RECENT previous index matters (it gives the
  smallest distance), so the map stores value -> last index.
- If seen before and i - lastIndex <= k -> true. Always overwrite with the new index.
- map.put(nums[0], 0) then loop from 1 (assumes non-empty array, which is guaranteed).
- Alternative: sliding window HashSet of size k (O(k) space).
- Time: O(n), Space: O(n).
*/
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        var map = new HashMap<Integer, Integer>();
        map.put(nums[0],0);
        for(int i=1; i<nums.length; i++){
            if(map.containsKey(nums[i])){
                if(i-map.get(nums[i])<=k){
                    return true;
                }
            }
                map.put(nums[i],i);

        }
        return false;
    }
}
