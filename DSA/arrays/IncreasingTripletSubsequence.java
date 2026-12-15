package DSA.arrays;

import java.util.Stack;

public class IncreasingTripletSubsequence {
    
    /**
     * Given an integer array nums, return true if there exists a triple of indices (i, j, k) such that i < j < k and nums[i] < nums[j] < nums[k]. If no such indices exists, return false.

 

        Example 1:

        Input: nums = [1,2,3,4,5]
        Output: true
        Explanation: Any triplet where i < j < k is valid.


        Example 2:

        Input: nums = [5,4,3,2,1]
        Output: false
        Explanation: No triplet exists.


        Example 3:

        Input: nums = [2,1,5,0,4,6]
        Output: true
        Explanation: The triplet (3, 4, 5) is valid because nums[3] == 0 < nums[4] == 4 < nums[5] == 6.
     */
}




/*
NOTES & INTUITION (Greedy: two smallest so far):
- `first` = smallest value seen, `second` = smallest value that has something
  smaller before it. Any num > second completes a triplet -> true.
- Use `<=` (not <) so equal values don't count as increasing.
- Gotcha: `first` may get updated AFTER `second` (e.g. [2,5,1,6]); that's fine,
  because `second` still proves an older smaller value existed before it.
- Time: O(n), Space: O(1).
*/
class Solution {
    public boolean increasingTriplet(int[] nums) {
        if (nums.length < 3) return false;

        int first = Integer.MAX_VALUE;  
        int second = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num; 
            } else {
               
                return true;
            }
        }

        return false; 
    }
}



// STACK SOLUTION



/*
NOTES & INTUITION (Monotonic increasing stack):
- Keep a strictly increasing stack; pop elements >= current, then push current.
- If the stack ever holds 3 elements -> they form an increasing triplet in order.
- Caveat / BUG: popping can throw away a valid smaller prefix. E.g. [1,2,0,3]:
  stack [1,2] -> 0 pops both -> [0] -> [0,3] -> never size 3, but 1<2<3 exists.
  The greedy first/second approach above is the correct one.
- Time: O(n) amortized, Space: O(n).
*/
// class Solution {
//     public boolean increasingTriplet(int[] nums) {
//         if (nums.length < 3) return false;

//         var stack = new Stack<Integer>();
//         for(int i =0; i<nums.length; i++){
//             while(!stack.isEmpty() && stack.peek()>=nums[i]){
//                 stack.pop();
//             }
//             stack.push(nums[i]);
//             if(stack.size()==3) return true;
//         }
//         return false;

//     }
// }

