package DSA.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    /**
     * 
     * Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.

    

    Example 1:

    Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
    Output: [[1,6],[8,10],[15,18]]
    Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].


    Example 2:

    Input: intervals = [[1,4],[4,5]]
    Output: [[1,5]]
    Explanation: Intervals [1,4] and [4,5] are considered overlapping.
     * 
     */
}




/*
NOTES & INTUITION (sort by start + extend current interval):
- After sorting by start, any interval that overlaps the current one must come
  right after it, so one linear pass is enough.
- Keep current [fi, fl]. Next start sf <= fl -> overlap -> fl = max(fl, end)
  (max matters for nested intervals like [1,10],[2,3]). Else push [fi,fl] and
  start a new current interval.
- Don't forget to add the last interval after the loop.
- `<=` means touching intervals ([1,4],[4,5]) are merged, as required.
- Converts List<List<Integer>> back to int[][] at the end (could use List<int[]>
  + list.toArray(new int[0][]) instead).
- Time: O(n log n), Space: O(n) for output. (Same code as the active solution below.)
*/
// class Solution {
//     public int[][] merge(int[][] intervals) {
//         Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
//         int fi=intervals[0][0];
//         int fl =intervals[0][1];
//         var  list = new ArrayList<List<Integer>>();
        
//         for(int i=1; i<intervals.length; i++){

//                int sf=intervals[i][0];
//                 if(sf<=fl){
//                     fl =Math.max(intervals[i][1],fl);

//                 }else{
//                     list.add(Arrays.asList(fi,fl));
//                     fi =intervals[i][0];
//                     fl = intervals[i][1];
//                 }

//         }
//             list.add(Arrays.asList(fi,fl));


//             int[][] ans = new int[list.size()][2];
//             for(int i=0; i<list.size(); i++){
//                 ans[i][0]=list.get(i).get(0);
//                 ans[i][1]=list.get(i).get(1);
//             }
//             return ans;
//     }
// }





/*
NOTES & INTUITION (active version, identical to the commented one above):
- Sort by start -> walk once, merging while next.start <= current.end.
- fl = Math.max(...) handles an interval fully contained in the current one.
- Assumes intervals.length >= 1 (intervals[0] accessed directly) - LeetCode guarantees it.
- `var` needs Java 10+.
- Time: O(n log n) sort + O(n) scan, Space: O(n) for the list/result.
*/
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int fi=intervals[0][0];
        int fl =intervals[0][1];
        var  list = new ArrayList<List<Integer>>();
        
        for(int i=1; i<intervals.length; i++){

         
               int sf=intervals[i][0];
                if(sf<=fl){
                    fl =Math.max(intervals[i][1],fl);

                }else{
                    list.add(Arrays.asList(fi,fl));
                    fi =intervals[i][0];
                    fl = intervals[i][1];
                }

        }
            list.add(Arrays.asList(fi,fl));


            int[][] ans = new int[list.size()][2];
            for(int i=0; i<list.size(); i++){
                ans[i][0]=list.get(i).get(0);
                ans[i][1]=list.get(i).get(1);
            }
            return ans;
    }
}






