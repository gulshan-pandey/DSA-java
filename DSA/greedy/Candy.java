package DSA.greedy;

import java.util.Arrays;

public class Candy {
    /**
     * 
     * There are n children standing in a line. Each child is assigned a rating value given in the integer array ratings.

        You are giving candies to these children subjected to the following requirements:

        Each child must have at least one candy.
        Children with a higher rating get more candies than their neighbors.
        Return the minimum number of candies you need to have to distribute the candies to the children.

        

        Example 1:

        Input: ratings = [1,0,2]
        Output: 5
        Explanation: You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
        Example 2:

        Input: ratings = [1,2,2]
        Output: 4
        Explanation: You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
        The third child gets 1 candy because it satisfies the above two conditions.
     */
}



/*
NOTES & INTUITION (two passes: left-to-right, then right-to-left):
- Give everyone 1 candy first (each child needs at least one).
- Pass 1 (L -> R): if rating[i] > rating[i-1], candies[i] = candies[i-1] + 1
  -> fixes the LEFT neighbour rule.
- Pass 2 (R -> L): if rating[i] > rating[i+1], candies[i] = max(candies[i], candies[i+1] + 1)
  -> fixes the RIGHT neighbour rule without breaking pass 1 (that's why max).
- Equal ratings have no constraint (e.g. [1,2,2] -> 1,2,1).
- Time: O(n), Space: O(n). (An O(1)-space slope-counting version also exists.)
*/
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        int totalCandies = 0;
        for (int candy : candies) {
            totalCandies += candy;
        }

        return totalCandies;
    }
}




