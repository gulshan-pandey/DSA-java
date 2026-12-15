package DSA.hashing;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    /**
     * 
     * Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

        You must write an algorithm that runs in O(n) time.

        

        Example 1:

        Input: nums = [100,4,200,1,3,2]
        Output: 4
        Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.


        Example 2:

        Input: nums = [0,3,7,2,5,8,4,6,0,1]
        Output: 9
     */
}




// Naive approach

/*
NOTES & INTUITION (Sort + linear scan):
- After sorting, a consecutive sequence becomes a contiguous run where
  nums[i+1] == nums[i] + 1.
- Duplicates (nums[i] == nums[i+1]) are skipped with `continue` so they don't
  break the streak; any other gap resets count to 1.
- max starts at 1 so a single element / all-gaps array returns 1; empty -> 0.
- Time: O(n log n) due to sort (violates the O(n) requirement), Space: O(1)
  (sort is in place; mutates input).
*/
// class Solution {
//     public int longestConsecutive(int[] nums) {
//         if (nums.length == 0) return 0;
//         Arrays.sort(nums);
//         int count =1;
//         int max = 1;
        
//         for(int i =0; i<nums.length-1; i++){
//             if(nums[i]+1 ==nums[i+1]){
//              count++;
//              max = Math.max(count, max);
//             }
//             else if(nums[i]==nums[i+1]) continue;
//             else count =1;
//         }
//         return max;
//     }
// }






// O(n) solution


/*
NOTES & INTUITION (HashSet + start-of-sequence check):
- Put all numbers in a set for O(1) lookups (also removes duplicates).
- Only start counting from a number `num` if (num - 1) is NOT in the set ->
  num is the beginning of a sequence. Then walk num+1, num+2, ... while present.
- Key trick: because we only expand from sequence starts, each number is
  visited by the inner while-loop at most once overall -> O(n) total.
- Iterate over `set` (not nums) so duplicates don't redo work.
- Time: O(n), Space: O(n).
*/
class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        HashSet<Integer> set = new HashSet<>();
        int max = 0;

        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                max = Math.max(max, currentStreak);
            }
        }

        return max;
    }
}