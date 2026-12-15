package DSA.binarysearch;

public class SearchInsertPosition {
    /**
     * Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

        You must write an algorithm with O(log n) runtime complexity.

        

        Example 1:

        Input: nums = [1,3,5,6], target = 5
        Output: 2
        Example 2:

        Input: nums = [1,3,5,6], target = 2
        Output: 1
        Example 3:

        Input: nums = [1,3,5,6], target = 7
        Output: 4
     */
}

/*
NOTES & INTUITION (First attempt - buggy, kept for reference):
- Same idea as the active solution (binary search, return l at the end).
- Bugs: declares `high` but uses `r` (won't compile), and
  mid = l + (r-l) is missing the /2 (it's just r -> becomes linear / wrong).
- Correct form: mid = l + (r - l) / 2.
*/
// class Solution {
//     public int searchInsert(int[] nums, int target) {
//         int l =0;
//         int high= nums.length-1;

//         while(l<=r){
//             int mid = l +(r-l);
//             if(nums[mid]==target) return mid;
//             if(nums[mid]<target) l = mid+1;
//             else if(nums[mid]>target) r =mid-1;
//         }

//        return l;
//     }
// }


/*
NOTES & INTUITION (Binary search, return low = lower bound):
- Standard binary search; if found return mid.
- If not found, loop ends with low = high + 1, and `low` is exactly the first
  index whose value > target -> the insert position (a.k.a. lower_bound).
- Handles edges naturally: target smaller than all -> 0, bigger than all -> n.
- mid = low + (high-low)/2 avoids int overflow.
- Time: O(log n), Space: O(1).
*/
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low =0;
        int high= nums.length-1;

        while(low<=high){
            int mid = low +(high-low)/2;
            if(nums[mid]==target) {
                 return mid;
            }
            if(nums[mid]<target) {
                low = mid+1;
            }
            else{
                 high =mid-1;
            }
        }

       return low;
    }
}
