package DSA.intervals;

import java.util.Arrays;

public class MinimumNumberOfArrowsToBurstBalloons {
    

    /**
     * 
     * There are some spherical balloons taped onto a flat wall that represents the XY-plane. The balloons are represented as a 2D integer array points where points[i] = [xstart, xend] denotes a balloon whose horizontal diameter stretches between xstart and xend. You do not know the exact y-coordinates of the balloons.

        Arrows can be shot up directly vertically (in the positive y-direction) from different points along the x-axis. A balloon with xstart and xend is burst by an arrow shot at x if xstart <= x <= xend. There is no limit to the number of arrows that can be shot. A shot arrow keeps traveling up infinitely, bursting any balloons in its path.

        Given the array points, return the minimum number of arrows that must be shot to burst all balloons.

        

        Example 1:

        Input: points = [[10,16],[2,8],[1,6],[7,12]]
        Output: 2
        Explanation: The balloons can be burst by 2 arrows:
        - Shoot an arrow at x = 6, bursting the balloons [2,8] and [1,6].
        - Shoot an arrow at x = 11, bursting the balloons [10,16] and [7,12].


        Example 2:

        Input: points = [[1,2],[3,4],[5,6],[7,8]]
        Output: 4
        Explanation: One arrow needs to be shot for each balloon for a total of 4 arrows.


        Example 3:

        Input: points = [[1,2],[2,3],[3,4],[4,5]]
        Output: 2
        Explanation: The balloons can be burst by 2 arrows:
        - Shoot an arrow at x = 2, bursting the balloons [1,2] and [2,3].
        - Shoot an arrow at x = 4, bursting the balloons [3,4] and [4,5].
     */
}





/*
NOTES & INTUITION (greedy: sort by END, shoot at the earliest end):
- Shooting at the smallest end point bursts that balloon and every balloon that
  started before it -> it's the best possible position for the first arrow.
- Sort by end; firstLast = end of the current arrow's balloon. Next balloon with
  start <= firstLast is already burst (<= because touching counts). Otherwise
  need a new arrow at this balloon's end.
- Integer.compare (not a[1]-b[1]) avoids overflow since values go up to +-2^31.
- Time: O(n log n), Space: O(1) extra (ignoring sort).
*/
class Solution {
    public int findMinArrowShots(int[][] points) {
        
        Arrays.sort(points,(a,b) -> Integer.compare(a[1],b[1]));
        int count =1;
        int firstLast=points[0][1];

        for(int i =1;i<points.length;i++){
            int secondFirst = points[i][0];

            if(secondFirst<=firstLast){
                continue;
            }else{
                count++;
                firstLast= points[i][1];
            }
        }

        return count;
    }
}





/*
NOTES & INTUITION (same greedy, keeps the whole prev balloon):
- Identical logic: sort by end, prev = balloon where the last arrow was shot
  (at prev[1]). If prev[1] >= current start, it's burst too; else new arrow.
- Storing prev[] instead of just the end value - same thing.
- Same as "non-overlapping intervals" style greedy; count of arrows = count of
  groups that share a common point.
- Time: O(n log n), Space: O(1) extra.
*/
// class Solution {
//     public int findMinArrowShots(int[][] arr) {
//         int n = arr.length;
//         Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
//         int prev[] = arr[0];
//         int ans = 1;
//         for(int i = 1; i < n; i++){
//             if (prev[1] >= arr[i][0]) 
//                 continue;
//             else{
//                 ans++;
//                 prev = arr[i];
//             }
//         }
//         return ans;   
//     }
// }