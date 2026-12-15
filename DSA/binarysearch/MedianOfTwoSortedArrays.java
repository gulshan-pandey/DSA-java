package DSA.binarysearch;
public class MedianOfTwoSortedArrays {
    /**
     * 
     * Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.

        The overall run time complexity should be O(log (m+n)).

        

        Example 1:

        Input: nums1 = [1,3], nums2 = [2]
        Output: 2.00000
        Explanation: merged array = [1,2,3] and median is 2.


        Example 2:

        Input: nums1 = [1,2], nums2 = [3,4]
        Output: 2.50000
        Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 
     */
}



// brute force O(nlogn)
/*
NOTES & INTUITION (copy both arrays + sort):
- Simplest idea: put everything in one array, sort, read the middle.
- Even length: average of ans[(len-1)/2] and ans[(len-1)/2 + 1] (the two middles).
  Odd length: ans[len/2].
- Cast to double before dividing (here the sum is cast, then /2 -> double division).
- Ignores that inputs are already sorted -> wasteful.
- Time: O((m+n) log(m+n)), Space: O(m+n).
*/

// class Solution {
//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
//         int[] ans = new int [nums1.length +nums2.length];
//         int i=0;
//         for(int n: nums1){
//             ans[i++]=n;
//         }
//         for(int n:nums2){
//             ans[i++]=n;
//         }

//         Arrays.sort(ans);
//          int len = ans.length;
//         if(ans.length%2==0){
//             int mid = (len-1)/2;
//             return (double)(ans[mid] + ans[mid+1])/2;
//         }
//         return (double)ans[len/2];
//     }
// }





//O(n) approach
/*
NOTES & INTUITION (two-pointer merge, like merge step of merge sort):
- Both arrays are sorted -> merge them with pointers i, j into ans in O(m+n).
- After the main loop, copy whatever is left in either array.
- Then pick the median exactly like the brute force (even -> avg of two middles).
- Time: O(m+n), Space: O(m+n) for the merged array.
- Not the required O(log(m+n)); the optimal is binary search on partition of the
  smaller array.
*/

// class Solution {
//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
//         int i =0; int j=0;
//         int []ans = new int[nums1.length + nums2.length];
//         int idx=0;
//          while (i < nums1.length && j < nums2.length) {
//         if (nums1[i] <= nums2[j]) {
//             ans[idx++] = nums1[i];
//             i++;
//         } else {
//             ans[idx++] = nums2[j];
//             j++;
//         }
//     }

//     // Copy remaining elements, if any
//     while (i < nums1.length) {
//         ans[idx++] = nums1[i];
//         i++;
//     }
//     while (j < nums2.length) {
//         ans[idx++] = nums2[j];
//         j++;
//     }

//             int len = ans.length;
//           if(ans.length%2==0){
//             int mid = (len-1)/2;
//             return (double)(ans[mid] + ans[mid+1])/2;
//         }
//         return (double)ans[len/2];

//     }
// }






// O(n)  && O(1)


/*
NOTES & INTUITION (merge without storing, only track the 2 middle elements):
- We only need the elements at merged indices idx1 = size/2 - 1 and idx2 = size/2,
  so simulate the merge with counter k and grab values when k hits those indices.
- Odd size -> median is element2 (index size/2). Even -> (element1 + element2) / 2.0.
- 2.0 forces double division; three loops = main merge + leftovers of each array.
- Could break early once k > idx2 (they don't, still correct).
- Edge: total size 1 -> idx1 = -1 never matches, but odd case only uses element2.
- Time: O(m+n), Space: O(1). Optimal O(log(min(m,n))) uses binary search on partitions.
*/
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         int m = nums1.length;
        int n = nums2.length;
        int size = m+n;
        
        int idx1 = (size/2)-1;
        int element1 = -1;
        
        int idx2 = size/2;
        int element2 = -1;
        
        int i = 0, j = 0, k = 0;
        
        while(i < m && j < n) {
            if(nums1[i] < nums2[j]) {
                if(k == idx1) {
                    element1 = nums1[i];
                }
                if(k == idx2) {
                    element2 = nums1[i];
                }
                i++;
            } else {
                if(k == idx1) {
                    element1 = nums2[j];
                }
                if(k == idx2) {
                    element2 = nums2[j];
                }
                j++;
            }
            k++;
        }
        
        while(i < m) {
            if(k == idx1) {
                element1 = nums1[i];
            }
            if(k == idx2) {
                element2 = nums1[i];
            }
            i++;
            k++;
        }
        
        while(j < n) {
            if(k == idx1) {
                element1 = nums2[j];
            }
            if(k == idx2) {
                element2 = nums2[j];
            }
            j++;
            k++;
        }

        if(size%2 == 1)
            return element2;
        
        return (element1 + element2)/2.0;
        
    }
}



