package DSA.twopointers;

public class MergeSortedArray {
    /**
     * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

        Merge nums1 and nums2 into a single array sorted in non-decreasing order.

        The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.

        

        Example 1:

        Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
        Output: [1,2,2,3,5,6]
        Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
        The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.
        Example 2:

        Input: nums1 = [1], m = 1, nums2 = [], n = 0
        Output: [1]
        Explanation: The arrays we are merging are [1] and [].
        The result of the merge is [1].
        Example 3:

        Input: nums1 = [0], m = 0, nums2 = [1], n = 1
        Output: [1]
        Explanation: The arrays we are merging are [] and [1].
        The result of the merge is [1].
        Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.
     */
}




/*
NOTES & INTUITION (three pointers, fill from the BACK):
- nums1 has free space at the end, so merge from largest to smallest: write at r
  (last slot) the bigger of nums1[r1] and nums2[r2]. Writing from the back never
  overwrites an unread nums1 element.
- Loop only while r2 >= 0: once nums2 is exhausted, the remaining nums1 elements
  are already in their correct place.
- r1 >= 0 check handles m == 0 / nums1 used up -> just copy nums2.
- if(n<=0) return is an early exit (the while would also skip it).
- Time: O(m+n), Space: O(1).
*/
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if(n<=0) return;
        int r =m+n-1;
        int r1 = m - 1;
        int r2 =n-1;
        while(r2>=0){
           if(r1 >= 0 && nums1[r1]>nums2[r2]){
            nums1[r]= nums1[r1];
            r1--;
           }else{
            nums1[r] = nums2[r2];
            r2--;
           }
           r--;
        }


    }


//SIMPLE BINARY SEARCH ALGO RECURSIVELY
/*
NOTES & INTUITION (unrelated snippet: recursive binary search):
- Not part of Merge Sorted Array - looks like a Search in Rotated Sorted Array
  style helper pasted here (it sits inside the Solution class as a comment).
- helper(s, e): mid = s + (e-s)/2 avoids int overflow; s > e -> not found (-1).
- Recurse left if target in [nums[s], nums[mid]), right if in [nums[mid], nums[e]].
- Caveat: these range checks only cover sorted halves; for a ROTATED array it misses
  cases (e.g. target in the unsorted half) and returns -1 - a proper rotated search
  first checks which half is sorted.
- Time: O(log n), Space: O(log n) recursion stack.
*/


    // class Solution {
    //     public int search(int[] nums, int target) {
    //         return helper(nums,target,0,nums.length-1);
    //     }
        
    
    //     public int helper(int [] nums, int target, int s, int e){
    //         if(s>e) return -1;
    //         int mid = s +(e-s)/2;
    //         if(nums[mid]==target) return mid;
    //         if(target>=nums[s] && target<nums[mid]){
    //             return helper(nums,target,s,mid-1);
    //         }
    //          if(target>=nums[mid] && target<=nums[e]){
    //             return helper(nums,target,mid+1,e);
    //         }
    //         return -1;
    //     }
        
    // }
}



