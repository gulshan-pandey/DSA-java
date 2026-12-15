package DSA.greedy;
public class JumpGame {
    /**
     * You are given an integer array nums. You are initially positioned at the array's first index, and each element in the array represents your maximum jump length at that position.

        Return true if you can reach the last index, or false otherwise.

        

        Example 1:

        Input: nums = [2,3,1,1,4]
        Output: true
        Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
        Example 2:

        Input: nums = [3,2,1,0,4]
        Output: false
        Explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.
     */
}



/*
NOTES & INTUITION (Greedy max reach, forward):
- `max` = farthest index reachable so far. Every index <= max is reachable,
  so at each i extend max with i + nums[i].
- max >= last index -> true (early exit).
- max < i+1 -> we are stuck at i (can't even step to i+1, e.g. a 0 we can't pass) -> false.
- nums.length == 1 -> already at the end.
- Time: O(n), Space: O(1).
*/
class Solution {
    public boolean canJump(int[] nums) {
        if( nums.length==1 )return true;
        int max = 0;            // 0 bcz initially 0 is the furtherest you can go 
        int len =nums.length-1;
        for(int i =0; i<nums.length; i++){
            int tempmax=i+nums[i];
            max = Math.max(max,tempmax);
            if(max>=len) return true;
            if(max<i+1) return false;
        }
        return false;
    }
}



/*
NOTES & INTUITION (Greedy max reach, loop only while i <= max):
- Same idea, cleaner: the loop condition i <= max itself means "i is reachable".
  If i passes max, we're stuck -> loop ends -> false.
- No need for the length==1 special case (max >= 0 = len returns true at i=0).
- No out-of-bounds: we return as soon as max >= len, so i never exceeds len.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean canJump(int[] nums) {
//         int max = 0;
//         int len = nums.length - 1;

//         for (int i = 0; i <= max; i++) {
//             max = Math.max(max, i + nums[i]);
//             if (max >= len) return true;  // Early exit if we can reach the last index
//         }
//         return false;  // Return false if the loop completes without reaching the end
//     }
// }




// opposite approach


/**
 the idea is that to check that the n-1th index is reachable or not by n-2th indexed number if yes then then goal becomes n-2th element else goal becomes n-1th element 
 and in the end we reached 0th index means the goal is reachable if the goal not becam 0th index meand we cannot reach the goal form the 0th index

 for full explanation --->  https://www.youtube.com/watch?v=Yan0cv2cLy8
 *  */


/*
NOTES & INTUITION (Backward greedy, shifting goal):
- Walk from the end: if index i can reach the current goal (i + nums[i] >= goal),
  then reaching i is enough -> move goal to i.
- At the end, goal == 0 means start can reach the last index.
- Why it works: reachability is transitive; we only need SOME path, and the
  closest reaching index is the easiest new target.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean canJump(int[] nums) {
//         int goal = nums.length - 1;

//         for (int i = nums.length - 2; i >= 0; i--) {
//             if (i + nums[i] >= goal) {
//                 goal = i;
//             }
//         }

//         return goal == 0;        
//     }
// }


