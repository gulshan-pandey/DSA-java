package DSA.binarysearch;

import java.util.Arrays;

public class SuccessfulPairsOfSpellsAndPotions {
    /*
     * 
     * You are given two positive integer arrays spells and potions, of length n and m respectively, where spells[i] represents the strength of the ith spell and potions[j] represents the strength of the jth potion.

        You are also given an integer success. A spell and potion pair is considered successful if the product of their strengths is at least success.

        Return an integer array pairs of length n where pairs[i] is the number of potions that will form a successful pair with the ith spell.

        

        Example 1:

        Input: spells = [5,1,3], potions = [1,2,3,4,5], success = 7
        Output: [4,0,3]
        Explanation:
        - 0th spell: 5 * [1,2,3,4,5] = [5,10,15,20,25]. 4 pairs are successful.
        - 1st spell: 1 * [1,2,3,4,5] = [1,2,3,4,5]. 0 pairs are successful.
        - 2nd spell: 3 * [1,2,3,4,5] = [3,6,9,12,15]. 3 pairs are successful.
        Thus, [4,0,3] is returned.



        Example 2:

        Input: spells = [3,1,2], potions = [8,5,8], success = 16
        Output: [2,0,2]
        Explanation:
        - 0th spell: 3 * [8,5,8] = [24,15,24]. 2 pairs are successful.
        - 1st spell: 1 * [8,5,8] = [8,5,8]. 0 pairs are successful. 
        - 2nd spell: 2 * [8,5,8] = [16,10,16]. 2 pairs are successful. 
        Thus, [2,0,2] is returned.
     * 
     */
}







/*
NOTES & INTUITION (Brute force - check every pair):
- For each spell, multiply with every potion and count products >= success.
- GOTCHA: spells[i]*potions[j] is int*int -> can overflow (1e5 * 1e5 = 1e10)
  before comparing with the long `success`; cast to long to be safe.
- `count=0` at the end is redundant (count is re-declared each iteration).
- Time: O(n*m) -> TLE for large inputs, Space: O(1) extra (besides ans).
*/
// class Solution {
//     public int[] successfulPairs(int[] spells, int[] potions, long success) {
//         int []ans  =new int[spells.length];

//         for(int i=0; i<spells.length; i++){

//             int count = 0;
//             for(int j=0; j<potions.length; j++){
//                 if(spells[i]*potions[j]>=success){
//                     count++;
//                 }
//             }
//             ans[i]=count;
//             count=0;

//         }

//         return ans;
//     }
// }




/*
NOTES & INTUITION (Sort potions + binary search per spell):
- After sorting potions, if potion[mid] works then every potion to its right
  works too (monotonic) -> binary search for the FIRST successful index.
- On success move high = mid-1 (look for an earlier one), else low = mid+1.
  Loop ends with `low` = first successful index -> count = potions.length - low.
- `(long) potions[mid]*spells[i]` cast avoids int overflow.
- Time: O(m log m + n log m), Space: O(1) extra (sort is in-place, besides ans).
*/
class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int []ans  =new int[spells.length];

        Arrays.sort(potions);

        for(int i=0; i<spells.length; i++){

            int low = 0;
            int high = potions.length -1;
            while(high>=low){
                int mid = low + (high-low)/2;

                if((long) potions[mid]*spells[i]>=success){
                   high = mid-1;
                }else{
                    low = mid+1;
                }
            }

            ans[i] = potions.length - low;

        }

        return ans;
    }
}



// MOST OPTIMIZED    by precomputing the needed value and then do binary search

/*
NOTES & INTUITION (Precompute needed potion + lowerBound):
- Instead of multiplying inside the search, compute the minimum potion needed:
  needed = ceil(success / spell) = (success + spell - 1) / spell (integer ceil trick).
- lowerBound = first index with potions[idx] >= needed (half-open [low, high)
  with high = length, so idx can be m when no potion works -> ans = 0).
- No multiplication in the search -> no overflow risk at all.
- Time: O(m log m + n log m), Space: O(1) extra.
*/
// class Solution {
//     public int[] successfulPairs(int[] spells, int[] potions, long success) {
//         int n = spells.length, m = potions.length;
//         int[] ans = new int[n];
        
//         Arrays.sort(potions);
        
//         for (int i = 0; i < n; i++) {
//             // For each spell, compute the minimum required potion value.
//             // This is essentially the ceiling of (success / spell).
//             long needed = (success + spells[i] - 1) / spells[i];
            
//             // Use binary search to find the first index in potions
//             // where potion value is >= needed.
//             int idx = lowerBound(potions, needed);
            
//             ans[i] = m - idx;
//         }
        
//         return ans;
//     }
    

//     private int lowerBound(int[] potions, long target) {
//         int low = 0, high = potions.length;
//         while (low < high) {
//             int mid = low + (high - low) / 2;
//             if (potions[mid] < target) {
//                 low = mid + 1;
//             } else {
//                 high = mid;
//             }
//         }
//         return low;
//     }
// }
