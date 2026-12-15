package DSA.binarysearch;
public class KthMissingPositiveNumber {
    
    /**
     * 
     * Given an array arr of positive integers sorted in a strictly increasing order, and an integer k.

        Return the kth positive integer that is missing from this array.

        

        Example 1:

        Input: arr = [2,3,4,7,11], k = 5
        Output: 9
        Explanation: The missing positive integers are [1,5,6,8,9,10,12,13,...]. The 5th missing positive integer is 9.
        Example 2:

        Input: arr = [1,2,3,4], k = 2
        Output: 6
        Explanation: The missing positive integers are [5,6,7,...]. The 2nd missing positive integer is 6.
     * 
     */
}




//LINEAR SEARCH ---brute force

/*
NOTES & INTUITION (Walk numbers 1, 2, 3, ... and count gaps):
- `current` goes 1, 2, 3...; pointer i over arr. If current == arr[i] it's present
  (i++), otherwise it's missing (count++). Return current when count hits k.
- i < arr.length check handles the case where the answer is beyond the last element.
- Time: O(n + k), Space: O(1).
*/
// class Solution {
//     public int findKthPositive(int[] arr, int k) {
//         int current =1;
//         int count=0;
//         int i=0;
        
//         while(count<k){
            
//             if(i<arr.length && current==arr[i]){
//                 i++;
//             }else{
//                 count++;
//             }

//             if(count==k){
//                 return current;
//             }
//             current++;
//         }

//         return current;
//     }
// }





// BINARY SEARCH

/*
NOTES & INTUITION (Binary search on "missing count"):
- With no gaps, arr[i] would be i+1. So missing numbers before index i =
  arr[i] - (i+1), and this count is non-decreasing -> binary search it.
- Find the last index where missing < k; after the loop max = that index, min = max+1.
- Answer = arr[max] + (k - missing(max)) = arr[max] + k - arr[max] + max + 1
  = max + 1 + k = min + k. (Also works when max = -1 -> answer is just k.)
- Time: O(log n), Space: O(1).
*/
class Solution {
   public int findKthPositive(int[] arr, int k) {
     
       int min =0;
       int max = arr.length-1;
       
       while(min<=max){
           int mid = min+(max-min)/2;
           int missing=arr[mid]-(mid+1);
           if(missing<k){
               min=mid+1;
           }else{
               max=mid-1;
           }
       }

           return min+k;
   }
}
