package DSA.prefixsum;

public class LongestSubArrayWithSumK {
    // Given an array arr containing n integers and an integer k. Your task is to find the length of the longest Sub-Array with the sum of the elements equal to the given value k.
}


//brute force

/*
NOTES & INTUITION (Brute force - all subarrays):
- Fix start i, extend end j, keep a running sum; whenever sum == K record the
  length (count = j - i + 1).
- Works with negatives/zeros since it checks every subarray.
- Storing all lengths in a List then streaming max is wasteful; a single
  `max` variable would do.
- Time: O(n^2), Space: O(n^2) worst case for the list (O(1) if using max).
*/
// class Solution {
//     // Function for finding maximum length of subarray with sum K
//     public static int lenOfLongSubarr(int A[], int N, int K) {
//         // List to store lengths of subarrays with sum K
//         List<Integer> list = new ArrayList<>();
//         for (int i = 0; i < N; i++) {
//             int sum = 0;
//             int count = 0;
//             for (int j = i; j < A.length; j++) {
//                 sum += A[j];
//                 count++;
//                 if (sum == K) {
//                     list.add(count);
//                 }
//             }
//         }
//         // Return the maximum length or 0 if no subarray with sum K found
//         return list.stream().max(Integer::compareTo).orElse(0);
        
//     }
    
    
// }








//optimized

/*
NOTES & INTUITION (Prefix sum + HashMap of first occurrence):
- sum(i..j) = prefix[j] - prefix[i-1]. We want prefix[j] - K seen earlier.
- map stores prefixSum -> FIRST index where it occurred. Store only if absent,
  so the earlier index is kept -> gives the LONGEST subarray.
- sum == K -> whole prefix 0..i is valid, length i + 1 (acts like map{0:-1}).
- Works with negative numbers and zeros (sliding window would not).
- Time: O(n), Space: O(n).
*/
// class Solution{
    
    // Function for finding maximum and value pair
//     public static int lenOfLongSubarr (int A[], int N, int K) {
        
//         Map<Integer,Integer> map = new HashMap<>();
//         int maxLength=0;
//         int sum=0;
//         for(int i=0; i<N;i++){
//             sum+=A[i];
//             if(sum==K){
//                 maxLength= i +1;
//             }
//             if(map.containsKey(sum-K)){
//                 maxLength= Math.max(maxLength,i-map.get(sum-K));
//             }
//             if(!map.containsKey(sum)){
                
//             map.put(sum,i);
//             }
//         }
//         return maxLength;
//     }
// }