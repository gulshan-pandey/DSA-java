package DSA.arrays;

import java.util.Arrays;

public class Hindex {
    /**
     * Given an array of integers citations where citations[i] is the number of citations a researcher received for their ith paper, return the researcher's h-index.

        According to the definition of h-index on Wikipedia: The h-index is defined as the maximum value of h such that the given researcher has published at least h papers that have each been cited at least h times.

        

        Example 1:

        Input: citations = [3,0,6,1,5]
        Output: 3
        Explanation: [3,0,6,1,5] means the researcher has 5 papers in total and each of them had received 3, 0, 6, 1, 5 citations respectively.
        Since the researcher has 3 papers with at least 3 citations each and the remaining two with no more than 3 citations each, their h-index is 3.

        Example 2:

        Input: citations = [1,3,1]
        Output: 1
 
     */
}




/*
NOTES & INTUITION (Sort + count from the top):
- After sorting ascending, walk from the largest citation downwards.
- `count` = papers accepted so far. The next paper (count+1-th best) is valid
  only if it has >= count+1 citations; otherwise no larger h is possible -> break.
- Works because the papers with the most citations are the best candidates for h.
- Edge: all zeros -> 0; h can never exceed n.
- Time: O(n log n) for sort, Space: O(1) extra (sorts input in place).
- Alt: counting-sort / bucket by min(c, n) gives O(n).
*/
class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);  // Sort the citations array
        int count = 0;  // Initialize count to 0

        for (int i = citations.length - 1; i >= 0; i--) {
            if (citations[i] >= count + 1) {        // kya count papers count+1 ya usse zada baar cite hue hain?
                count++;
            } else {
                break;  
            }
        }
        return count; 
    }
}
