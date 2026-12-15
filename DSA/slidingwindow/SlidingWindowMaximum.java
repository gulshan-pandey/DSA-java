package DSA.slidingwindow;

import java.util.ArrayDeque;
import java.util.Stack;


// Use a deque to efficiently keep track of the maximum element within each sliding window by removing elements that are no longer useful or outside the window's range


// whenever you need the greatest or smallest element in the current window in a constant complexity/window ,you should think of monotonic stack   ~Striver

public class SlidingWindowMaximum {
    /*
     * You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position.

        Return the max sliding window.


        Example 1:

        Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
        Output: [3,3,5,5,6,7]
        Explanation: 
        Window position                Max
        ---------------               -----
        [1  3  -1] -3  5  3  6  7       3
        1 [3  -1  -3] 5  3  6  7       3
        1  3 [-1  -3  5] 3  6  7       5
        1  3  -1 [-3  5  3] 6  7       5
        1  3  -1  -3 [5  3  6] 7       6
        1  3  -1  -3  5 [3  6  7]      7


        Example 2:

        Input: nums = [1], k = 1
        Output: [1]


     */

}




// //    Company Tags                     : Media.Net (Directi, 2023 repeated), Google, Zenefits, Microsoft, Zoho, Flipkart, Amazon, Directi, SAP Labs
// //     Leetcode Link                   : https://leetcode.com/problems/sliding-window-maximum/



// 1st approach   ---> Maintaing a decreasing monotonic queue to track the maximum in each sliding window.



/*
NOTES & INTUITION (Monotonic decreasing deque of VALUES, i/j window):
- Deque front always holds the max of the current window.
- Before adding nums[j], pop from back every value < nums[j]: they can never be
  a max again while nums[j] (newer and bigger) is in the window.
- Strict `<` keeps equal values, so duplicates of the max are not lost.
- When window size hits k: record front; if the outgoing nums[i] equals the
  front, poll it (it's leaving the window), then slide i++, j++.
- Each element added/removed at most once.
- Time: O(n), Space: O(k) for the deque + O(n-k+1) for output.
*/
// class Solution {
//     public int[] maxSlidingWindow(int[] nums, int k) {
//         int n = nums.length; int index=0;
//         int []ans= new int[n-k+1];
//         ArrayDeque<Integer> q= new ArrayDeque<>();           //its a monotonic queue

//         int i =0;
//         int j =0;

//         while(j<n){

//             while(!q.isEmpty() && q.peekLast()<nums[j]){
//                 q.pollLast();
//             }
//             q.add(nums[j]);

//             if(j-i+1<k){
//                 j++;
//             }
//             else if(j-i+1==k){
//                 ans[index++]=q.peekFirst();

//                 if(nums[i]==q.peekFirst()){
//                     q.pollFirst();
//                 }

//             i++;
//             j++;
//             }


//         }
//         return ans;
//     }
// }





/*
NOTES & INTUITION (Same monotonic deque, concise l/r version):
- r always moves forward; l moves only after a full window is recorded.
- Removes the "if size < k" branch: just check r-l+1 == k.
- Storing indices instead of values is the more common variant
  (pop front when index <= r-k) - avoids the value-equality check.
- Time: O(n), Space: O(k).
*/
// public class Solution {                                  // same solution but changed few lines and made concize
//     public int[] maxSlidingWindow(int[] nums, int k) {
//         int n = nums.length;
//         ArrayDeque<Integer> q= new ArrayDeque<>(); 
//         int index=0;
//         int [] ans = new int[n-k+1];
//         int l =0;
//         int r =0;
//         while(r<n){
//             while(!q.isEmpty() && q.peekLast()<nums[r]){
//                 q.pollLast();
//             }
//             q.add(nums[r]);

//             if(r-l+1==k){
//                 ans[index++]= q.peekFirst();

//                 if(nums[l]==q.peekFirst()) q.pollFirst();

//                 l++;
//             }
//                 r++;
//         }
//         return ans;
//     }
// }





//Approach 2 ---->  using stack to save next greater element or every element of the nums array

// https://www.youtube.com/watch?v=tCVOQX3lWeI    ----> for explanation


/*
NOTES & INTUITION (Next Greater Element array + jumping):
- Step 1: monotonic stack from the right builds arr[i] = index of next strictly
  greater element (n if none). `<=` pop makes it strictly greater.
- Step 2: for window starting at i, start at i and keep jumping to the next
  greater index while it is still inside the window (<= i+k-1). Where the
  jumps stop is the window max.
- Caveat: jumping can take up to k steps per window (e.g. increasing array),
  so worst case is O(n*k), not O(n) like the deque approach.
- Time: O(n) for NGE + O(n*k) worst for jumps, Space: O(n).
*/
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n =nums.length;
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[n];
        stack.push(n-1);
        arr[n-1]=n;

        for(int i=n-2; i>=0;i--){               //here finding the next maximum numbers array of the nums array
           
                while(stack.size()>0 && nums[stack.peek()]<=nums[i]){
                    stack.pop();
                }
                if(stack.isEmpty()) arr[i] =n;
                else arr[i] = stack.peek();

                stack.push(i);
        } 

        int[] result = new int[n - k + 1];
        int j=0;
        for (int i = 0; i <= n - k; i++) {
            // Find maximum number in the window starting at i
            int windowMaxIndex = i;
            while (arr[windowMaxIndex] <= i + k - 1) {
                windowMaxIndex = arr[windowMaxIndex];
            }
            result[j++] = nums[windowMaxIndex];
        }

        return result;
    }

}


