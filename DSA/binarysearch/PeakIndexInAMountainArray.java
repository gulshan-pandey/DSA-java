package DSA.binarysearch;

public class PeakIndexInAMountainArray {
    /**
     * Same another Question -->  https://leetcode.com/problems/find-peak-element/description/
     * 
     * You are given an integer mountain array arr of length n where the values increase to a peak element and then decrease.

        Return the index of the peak element.

        Your task is to solve it in O(log(n)) time complexity.

        

        Example 1:

        Input: arr = [0,1,0]

        Output: 1


        Example 2:

        Input: arr = [0,2,1,0]

        Output: 1


        Example 3:

        Input: arr = [0,10,5,2]

        Output: 1
     */
}

/*
 *  Tutorial ->  https://youtu.be/W9QJ8HaRvJQ?si=O6tymBqmt8l5Z-Tl&t=7673
 * 
 *  Two Approaches
 */



/*
NOTES & INTUITION (binary search comparing with LEFT neighbour, low <= high):
- Mountain = increasing then decreasing. If arr[mid-1] > arr[mid], mid is on the
  decreasing slope -> peak is left (high = mid-1); otherwise mid is on the
  increasing slope (or is the peak) -> low = mid+1.
- `mid != 0` guard avoids arr[-1].
- When the loop ends (low = high+1), high is the last index of the increasing part
  = the peak -> return high.
- Time: O(log n), Space: O(1).
*/
// class Solution {
//     public int peakIndexInMountainArray(int[] arr) {
//         int low =0,high =arr.length-1;

//         while(low<=high){
//             int mid = low + (high-low)/2;
//             if(mid!=0 && arr[mid-1]>arr[mid]){
//                 // means you(mid) are on the decreasing part
//                 // so update high
//                 high =mid-1;
//             }else{
//                 // means you(mid) are on the increasing part
//                 // so update low
//                 low =mid+1;
//             }
//         }
//         return high;
//     }
// }



/*
NOTES & INTUITION (binary search comparing with RIGHT neighbour, low < high):
- arr[mid] < arr[mid+1] -> still climbing, peak is strictly right -> low = mid+1.
- Else mid is on the way down OR is the peak -> keep it: high = mid (not mid-1).
- Must be `low < high`: with `<=` and high = mid, low == high would loop forever.
- mid+1 is always valid since mid < high inside the loop.
- Loop ends with low == high == peak. Same code solves LC 162 Find Peak Element.
- Time: O(log n), Space: O(1).
*/
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0, high = arr.length - 1;
        
        while (low < high) {                        // important to consider ans it might go into infinite loop
            int mid = low + (high - low) / 2;
            if (arr[mid] < arr[mid + 1]) {
                // Peak is on the right side
                low = mid + 1;
            } else {
                // Peak is here or on the left side
                high = mid;
            }
        }
        return low; // or high, they're the same at this point
    }
}