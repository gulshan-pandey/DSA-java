package DSA.intervals;
import java.util.Arrays;

public class NonoverlappingIntervals {
    /**
     * 
     * Given an array of intervals intervals where intervals[i] = [starti, endi], return the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping.

 

        Example 1:

        Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
        Output: 1
        Explanation: [1,3] can be removed and the rest of the intervals are non-overlapping.


        Example 2:

        Input: intervals = [[1,2],[1,2],[1,2]]
        Output: 2
        Explanation: You need to remove two [1,2] to make the rest of the intervals non-overlapping.


        Example 3:

        Input: intervals = [[1,2],[2,3]]
        Output: 0
        Explanation: You don't need to remove any of the intervals since they're already non-overlapping.
     */
}




// just opposite to N meetings in a room  -->   https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1

/*
NOTES & INTUITION (greedy, sort by end -> keep max non-overlapping, answer = n - kept):
- Min removals = total - max number of intervals we can KEEP without overlap.
- Max kept = N-meetings / activity selection: sort by end, always keep the one that
  ends earliest, so the remaining timeline is as large as possible.
- `>=` because touching intervals ([1,2],[2,3]) do NOT overlap here
  (N-meetings uses `>` instead).
- Integer.compare avoids overflow that a[1]-b[1] could cause with big negatives.
- Gotcha: intervals[0] assumes at least one interval (true per constraints).
- Time: O(n log n), Space: O(log n) sort stack (in-place sort).
*/
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[1],b[1]));
            int count =1;

          int curr = intervals[0][1];
        for(int i =1; i<intervals.length; i++){
            if(intervals[i][0]>=curr){
                count++;
                curr=intervals[i][1];
            }
        }


        return intervals.length-count;
    }
}




/*
NOTES & INTUITION (greedy, count removals directly):
- Same sort-by-end idea, but count the overlapping ones instead of the kept ones.
- f = end of the last KEPT interval. If next start < f -> overlap -> remove it
  (count++) and do NOT update f (we keep the earlier-ending one).
- Otherwise keep it and move f to its end.
- The println is just debug output (slows it down on LeetCode).
- Time: O(n log n), Space: O(log n).
*/
// class Solution {
//     public int eraseOverlapIntervals(int[][] intervals) {
//         Arrays.sort(intervals,(a,b) -> Integer.compare(a[1],b[1]));
//         System.out.println(Arrays.deepToString(intervals));
//         int count =0;
//         int f=intervals[0][1];
//         for(int i=1; i<intervals.length; i++){
//             if(f>intervals[i][0]){
//                 count++;
//             }else f=intervals[i][1];

//         }
//         return count;
//     }
// }





/*
NOTES & INTUITION (greedy with end = Integer.MIN_VALUE sentinel):
- Same as above but starts with end = MIN_VALUE so the first interval is always
  kept inside the loop -> no special handling of intervals[0], works for empty input.
- interval[0] >= end -> no overlap, keep it (end = its end); else count++ (remove).
- Cleanest version of the three.
- Time: O(n log n), Space: O(log n).
*/
// class Solution {
//     public int eraseOverlapIntervals(int[][] intervals) {
//         // Sort intervals based on end time
//         Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        
//         int count = 0;
//         int end = Integer.MIN_VALUE;
        
//         for (int[] interval : intervals) {
//             if (interval[0] >= end) {
//                 // No overlap, update end
//                 end = interval[1];
//             } else {
//                 // Overlap found, increment count
//                 count++;
//             }
//         }
        
//         return count;
//     }
// }


