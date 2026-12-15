package DSA.slidingwindow;

import java.util.TreeMap;

public class ShortestSubarrayWithSumAtLeastK {
    /*
     * Given an integer array nums and an integer k, return the length of the shortest non-empty subarray of nums with a sum of at least k. If there is no such subarray, return -1.

        A subarray is a contiguous part of an array.

        

        Example 1:

        Input: nums = [1], k = 1
        Output: 1


        Example 2:

        Input: nums = [1,2], k = 4
        Output: -1


        Example 3:

        Input: nums = [2,-1,2], k = 3
        Output: 3
     * 
     */
}


/*
NOTES & INTUITION (Prefix sum + TreeMap floorEntry):
- Need prefix[r] - prefix[i] >= k  ->  prefix[i] <= prefix[r] - k.
- TreeMap (sorted by prefix sum) gives all such i via floorEntry(sum - k).
- Once an entry i is used with the current r, it's removed: any later r gives a
  longer window, so it can never improve the answer again.
- `if(sum >= k)` covers subarray starting at index 0 (no prefix 0 in the map).
- put(sum, r) overwrites equal sums with the later index -> shorter windows.
- Sliding window alone fails here because of NEGATIVE numbers.
- Note: `nums[r] > k` early return is a shortcut (== k is still found later).
- Time: O(n log n), Space: O(n). Use long for sums to avoid overflow.
*/
class Solution {
    public int shortestSubarray(int[] nums, int k) {
        var mp = new TreeMap<Long,Integer>(); 
        int minlen = Integer.MAX_VALUE;
        long sum=0;
      
        for(int r= 0; r<nums.length; r++){
             if(nums[r]>k) return 1;
             sum+=nums[r];
             if(sum>=k){
                minlen = Math.min(minlen,r+1);
             }
             long remainingsum =sum-k;
             var entry = mp.floorEntry(remainingsum);
             while(entry!=null){
                int index = entry.getValue();
                minlen = Math.min(minlen,r -index);
                mp.remove(entry.getKey());
                entry = mp.floorEntry(entry.getKey()-1);
             
             }
             mp.put(sum,r);
             }
        
        return minlen==Integer.MAX_VALUE? -1: minlen;
    }
}




/*
NOTES & INTUITION (Prefix sum + monotonic deque - the classic optimal):
- prefixSum[0] = 0 handles subarrays starting at index 0.
- Front pops: while prefix[i] - prefix[front] >= k, record i - front and pop
  front (a later i can only give a longer window for that start).
- Back pops: if prefix[i] <= prefix[back], back is useless (i is a later AND
  smaller-or-equal start), so pop it -> deque stays increasing in prefix sum.
- Each index pushed/popped once.
- Needs java.util.Deque / LinkedList imports if uncommented (file imports only TreeMap).
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int shortestSubarray(int[] nums, int k) {
//         int n = nums.length;
//         long[] prefixSum = new long[n + 1];
//         for (int i = 0; i < n; i++) {
//             prefixSum[i + 1] = prefixSum[i] + nums[i];
//         }
        
//         int shortest = n + 1;
//         Deque<Integer> deque = new LinkedList<>();
        
//         for (int i = 0; i <= n; i++) {
//             while (!deque.isEmpty() && prefixSum[i] - prefixSum[deque.peekFirst()] >= k) {
//                 shortest = Math.min(shortest, i - deque.pollFirst());
//             }
//             while (!deque.isEmpty() && prefixSum[i] <= prefixSum[deque.peekLast()]) {
//                 deque.pollLast();
//             }
//             deque.offerLast(i);
//         }
        
//         return shortest == n + 1 ? -1 : shortest;
//     }
// }


