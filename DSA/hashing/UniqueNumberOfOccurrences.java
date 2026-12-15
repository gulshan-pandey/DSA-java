package DSA.hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class  UniqueNumberOfOccurrences {
    
    /**
     * 
     * Given an array of integers arr, return true if the number of occurrences of each value in the array is unique or false otherwise.

        

        Example 1:

        Input: arr = [1,2,2,1,1,3]
        Output: true
        Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.



        Example 2:

        Input: arr = [1,2]
        Output: false



        Example 3:

        Input: arr = [-3,0,1,-3,1,1,1,-3,10,0]
        Output: true
     */
}



/*
NOTES & INTUITION (Frequency map + HashSet of counts):
- Count each value in a HashMap, then put every count into a HashSet.
- set.add() returns false if the count is already present -> two values share the
  same frequency -> return false.
- The second set.add(...) after the check is redundant (already added).
- Alternative: compare map.size() with new HashSet<>(map.values()).size().
- Time: O(n), Space: O(n).
*/
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        var map = new HashMap<Integer,Integer>();

        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        var set = new HashSet<Integer>();

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(!set.add(entry.getValue())){
                return false;
            }
            set.add(entry.getValue());
        }
        return true;
    }
}