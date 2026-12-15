package DSA.heap;

import java.util.PriorityQueue;

public class KthLargestElementInAnArray {
    

    /**
     * 
     * Given an integer array nums and an integer k, return the kth largest element in the array.

        Note that it is the kth largest element in the sorted order, not the kth distinct element.

        Can you solve it without sorting?

        

        Example 1:

        Input: nums = [3,2,1,5,6,4], k = 2
        Output: 5



        Example 2:

        Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
        Output: 4
     */
}



/*
NOTES & INTUITION (Sort):
- After ascending sort, the kth largest sits at index n - k.
- Duplicates count separately (not kth distinct), which sorting handles naturally.
- Needs `import java.util.Arrays;` if uncommented.
- Time: O(n log n), Space: O(1) extra (O(log n) sort stack).
*/
// Using Sort
// class Solution {
//     public int findKthLargest(int[] nums, int k) {
//      Arrays.sort(nums);

//     return nums[nums.length-k];

//     }
// }






// Using Priority Queue

/*
NOTES & INTUITION (Min-heap of size k):
- Keep the k largest elements seen so far in a MIN-heap; its top (peek) is the
  smallest of those k = the kth largest overall.
- Heap not full -> add. Else if new element > top -> poll top and add new one
  (anything <= top can't be in the top k).
- new PriorityQueue<>(k): k is just the initial capacity; default order = min-heap.
- Time: O(n log k), Space: O(k).
- Alt: Quickselect -> average O(n).
*/
class Solution {
    public int findKthLargest(int[] nums, int k) {
        
      PriorityQueue <Integer> q = new PriorityQueue<>(k);

      for(int i : nums){
        if(q.size()<k){
            q.add(i);
        }else{
            if(i>q.peek()){
                q.poll();
                q.add(i);
            }
        }
      }
         return q.peek();
    }
}

 
