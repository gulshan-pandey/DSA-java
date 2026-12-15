package DSA.hashing;

import java.util.HashMap;
import java.util.Map;

public class CountNumberOfBadPairs {
    /*
     * 
     * You are given a 0-indexed integer array nums. A pair of indices (i, j) is a bad pair if i < j and j - i != nums[j] - nums[i].
     * Return the total number of bad pairs in nums.
     * 
     * 
     * 
     * Example 1:

        Input: nums = [4,1,3,3]
        Output: 5
        Explanation: The pair (0, 1) is a bad pair since 1 - 0 != 1 - 4.
        The pair (0, 2) is a bad pair since 2 - 0 != 3 - 4, 2 != -1.
        The pair (0, 3) is a bad pair since 3 - 0 != 3 - 4, 3 != -1.
        The pair (1, 2) is a bad pair since 2 - 1 != 3 - 1, 1 != 2.
        The pair (2, 3) is a bad pair since 3 - 2 != 3 - 3, 1 != 0.
        There are a total of 5 bad pairs, so we return 5.
     */

     
     public static void main(String[] args) {
        boolean value = true;
        int val = value ? 1 : 0;
        System.out.println(val);

        String word = "8899";
        String wor = word.substring(0,1+1);
        
        int num = Integer.parseInt(wor);
        System.out.println(num);

        
     }
}







//optimized


//total number of pairs =n*((n-1)/2)
//we need to find the good pairs then substract with total number ot pairs
//
/*
NOTES & INTUITION (Complement counting + HashMap of nums[i] - i):
- Good pair: j - i == nums[j] - nums[i]  <=>  nums[i] - i == nums[j] - j.
  So group indices by key diff = nums[i] - i.
- Bad = total pairs - good pairs; total = n*(n-1)/2 (cast to long first!).
- While scanning, each index pairs as "good" with every earlier index of the
  same diff -> goodpair += map.get(diff), then increment that diff's count.
- Use long for counts: n up to 1e5 -> ~5e9 pairs overflows int.
- Time: O(n), Space: O(n).
*/
//class Solution {
//    public long countBadPairs(int[] nums) {
//        Map<Integer, Integer> map = new HashMap<>();
//        int n = nums.length;
//          long total = (long) n * (n - 1) / 2;
//        long goodpair = 0;
//        for (int i = 0; i < nums.length; i++) {
//           int diff = nums[i]- i;
//            if(map.containsKey(diff)){
//                goodpair+=map.get(diff);
//            }
//           map.put(diff,map.getOrDefault(diff,0)+1);
//
//        }
//        return total- goodpair;
//    }
//}




