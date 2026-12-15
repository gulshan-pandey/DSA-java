package DSA.greedy;

import java.util.Arrays;

public class AssignCookies {
    /**
     * Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.

        Each child i has a greed factor g[i], which is the minimum size of a cookie that the child will be content with; and each cookie j has a size s[j]. If s[j] >= g[i], we can assign the cookie j to the child i, and the child i will be content. Your goal is to maximize the number of your content children and output the maximum number.

        

        Example 1:

        Input: g = [1,2,3], s = [1,1]
        Output: 1
        Explanation: You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3. 
        And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
        You need to output 1.
        Example 2:

        Input: g = [1,2], s = [1,2,3]
        Output: 2
        Explanation: You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2. 
        You have 3 cookies and their sizes are big enough to gratify all of the children, 
        You need to output 2.
     * 
     */
}

/*
NOTES & INTUITION (Greedy + sort + two pointers):
- Sort greed g and cookie sizes s. Try to satisfy the least greedy child with
  the smallest cookie that works -> big cookies are saved for greedier kids.
- If cookie s[j] satisfies child g[i] -> child is content (i++).
- Cookie pointer j moves every iteration: either used, or too small for this child
  (and so too small for every greedier child too) -> discard it.
- i at the end = number of content children.
- Time: O(n log n + m log m) for sorting, Space: O(1) extra (ignoring sort).
*/
class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0;        // pointer for greed factors
        int j=0;        // pointer for cookie sizes
        while(j<s.length && i<g.length){
            if(g[i]<=s[j]){     // if the cookie can satisfy the child's greed
                i++;
            }

            j++;            // move to the next cookie
        }
        return i;              // return number of content children// return number of content children
    }
}

