package DSA.greedy;
public class JumpGameII {
    /**
     * You are given a 0-indexed array of integers nums of length n. You are initially positioned at nums[0].

        Each element nums[i] represents the maximum length of a forward jump from index i. In other words, if you are at nums[i], you can jump to any nums[i + j] where:

        0 <= j <= nums[i] and
        i + j < n
        Return the minimum number of jumps to reach nums[n - 1]. The test cases are generated such that you can reach nums[n - 1].

        

        Example 1:

        Input: nums = [2,3,1,1,4]
        Output: 2
        Explanation: The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.
        Example 2:

        Input: nums = [2,3,0,1,4]
        Output: 2
     */

}






/*
NOTES & INTUITION (Greedy level-BFS with window end):
- Think of it as BFS: each "level" = range of indices reachable with `jumps` jumps.
- furtherest = max reach from indices in the current window; when i hits
  currJumpEnd, the current level is done -> jumps++ and window end = furtherest.
- Loop runs to n-1 (not including last index), so we don't count an extra jump
  when we're already standing on the end.
- `nums[0] >= n -> return 1` is just an early exit (loop would give the same).
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int jump(int[] nums) {
//         int n = nums.length-1;
//         int jumps =0;
//         if(nums.length==1) return 0;

//         if(nums[0]>=n) return jumps+1;

//         int currJumpEnd = 0;
//         int furtherest=0;
//         for(int i=0;i<n; i++){
//            furtherest=Math.max(furtherest,i+nums[i]);

//            if(currJumpEnd==i){
//             jumps++;
//             currJumpEnd = furtherest;
//            }
//         }
//         return jumps;
//     }
// }







/*
NOTES & INTUITION (Greedy level-BFS + early break):
- Same implicit BFS: [prev end+1 .. endOfCurrentJump] is one level; `farthest` is
  the best reach from that level.
- When i == endOfCurrentJump we must jump (take one more level) -> jumps++,
  new end = farthest. Greedy picks the jump that reaches farthest, so fewest jumps.
- Iterate i < n-1: reaching the last index doesn't need another jump.
- Break early once endOfCurrentJump >= n-1.
- Length 1 -> 0 jumps. Problem guarantees the end is reachable.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int jump(int[] nums) {
        if (nums.length == 1) return 0; // No jumps needed if already at the last index
        
        int jumps = 0;  // Number of jumps needed
        int farthest = 0;  // The farthest we can reach with the current jump
        int endOfCurrentJump = 0;  // The point we can reach in the current jump
        
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);  // Update the farthest point we can reach
            
            if (i == endOfCurrentJump) {  // Time to make another jump
                jumps++;
                endOfCurrentJump = farthest;  // Set the new end of the current jump range
                
                if (endOfCurrentJump >= nums.length - 1) {
                    break;  // If we can reach the end, break early
                }
            }
        }
        
        return jumps;
    }
}

