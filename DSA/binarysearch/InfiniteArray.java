package DSA.binarysearch;
public class InfiniteArray {

/**
 * 
 * Find the element in the Infinitely length  sorted Array
 * 
 * problem -- https://www.geeksforgeeks.org/find-position-element-sorted-array-infinite-numbers/#:~:text=Since%20array%20is%20sorted%20we,2%20and%20apply%20binary%20search%20.
 * 
 *the approach is to apply reverse binary search
 */

/*
NOTES & INTUITION (Exponential range search + binary search):
- Array is "infinite" so we can't use arr.length; instead grow a window [start, end].
- While target > arr[end], move start to end+1 and double the window size
  (end = end + size*2). Once target <= arr[end], target must lie in [start, end].
- Then run normal binary search in that window. mid = start + (end-start)/2 avoids overflow.
- Caveat: on a real finite array (like the demo) `end` can go past arr.length
  -> ArrayIndexOutOfBounds if target > every element.
- Time: O(log p) where p = position of target (range doubling + binary search), Space: O(1).
*/
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90,
                100, 130, 140, 160, 170};
        int target = 10;
        System.out.println(ans(arr, target));
    }
    static int ans(int[] arr, int target) {
        // first find the range
        // first start with a box of size 2
        int start = 0;
        int end = 1;

        // condition for the target to lie in the range
        while (target > arr[end]) {
            int temp = end + 1; // this is my new start
            // double the box value
            // end = previous end + sizeofbox*2
            end = end + (end - start + 1) * 2;
            start = temp;
        }
        return binarySearch(arr, target, start, end);

    }
    static int binarySearch(int[] arr, int target, int start, int end) {
        while(start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that (start + end) exceeds the range of int in java
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                // ans found
                return mid;
            }
        }
        return -1;
    }
}