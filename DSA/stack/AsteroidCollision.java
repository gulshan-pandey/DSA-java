package DSA.stack;
public class AsteroidCollision {
    /*
     * We are given an array asteroids of integers representing asteroids in a row.

        For each asteroid, the absolute value represents its size, and the sign represents its direction (positive meaning right, negative meaning left). Each asteroid moves at the same speed.

        Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will explode. If both are the same size, both will explode. Two asteroids moving in the same direction will never meet.

        

        Example 1:

        Input: asteroids = [5,10,-5]
        Output: [5,10]
        Explanation: The 10 and -5 collide resulting in 10. The 5 and 10 never collide.
        Example 2:

        Input: asteroids = [8,-8]
        Output: []
        Explanation: The 8 and -8 collide exploding each other.
        Example 3:

        Input: asteroids = [10,2,-5]
        Output: [10]
        Explanation: The 2 and -5 collide resulting in -5. The 10 and -5 collide resulting in 10.
    
        Assume the asteroids index is there position in space and negative signed asteroids are moving towards 0th index and positive asteroids are moving towards lasts index.
        for example :-

        [1,-2,10,-5]
        here, 1 and -2 will collide and 10 and -5 will collide but -2 and 10 wont collide.
        result -> [-2, 10]
        [-4, 6]
        here, -4 will move left and 6 to its right and will never collide
        result -> [-4, 6]
        but in
        [4, -6] 4 and -6 will collide and stronger asteroids will remain, as 6 is stronger than 4 , so -6 will remain resulting [-6].


     * 
     */
}


// SIMPLEST APPROACH

/*
NOTES & INTUITION (Stack, sum of top + incoming):
- Stack holds survivors so far. A collision only happens when top > 0 (moving right)
  and incoming ast < 0 (moving left). (-, +) never collide.
- Compare by sum: top + ast > 0 -> top wins, incoming destroyed (ast = 0);
  < 0 -> top destroyed (pop) and keep checking deeper; == 0 -> both destroyed.
- ast = 0 acts as a "destroyed" flag that also stops the while loop.
- Build answer by popping into the array from the back to keep original order.
- Time: O(n) (each asteroid pushed/popped once), Space: O(n).
*/
// class Solution {
//     public int[] asteroidCollision(int[] asteroids) {
//         Stack<Integer> stack = new Stack<>();

//         for (int ast : asteroids) {
//             //collision condition
//             while(!stack.isEmpty() && stack.peek()>0 && ast<0){
//                 int top = stack.peek();
//                 if(top + ast >0){
//                     ast=0;
//                 }else if(top + ast <0){
//                 stack.pop();
//                 } else {  //sum=0 
//                  stack.pop();
//                  ast=0;
//                 }
//             }

//             if(ast!=0){
//                 stack.push(ast);
//             }
//         }
        
//         int [] res = new int[stack.size()];
//         for(int i = res.length-1; i>=0;i--){
//             res[i]=stack.pop();
//         }

//         return res;
//     }
// }





/*
NOTES & INTUITION (Stack, compare absolute sizes):
- Same idea as above but compares Math.abs(nums[i]) vs Math.abs(stack.peek()).
- Incoming bigger -> pop and keep colliding; top bigger -> nums[i] = 0 (destroyed);
  equal -> pop AND nums[i] = 0.
- Modifies the input array (sets destroyed asteroid to 0) - side effect on input.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int[] asteroidCollision(int[] nums ){
//         var stack = new Stack<Integer>();
//         for(int i=0 ;i<nums.length; i++){
//             while((!stack.isEmpty() )&& (stack.peek()>0) && (nums[i]<0)){
//                 if(Math.abs(nums[i])>Math.abs(stack.peek())) {
//                     stack.pop();
//                 }else if(Math.abs(stack.peek())>Math.abs(nums[i])){
//                     nums[i] = 0;
//                 }  
//                 else{
//                     stack.pop();
//                     nums[i] = 0;
//                 }
//             }
//                 if(nums[i]!=0){
//                 stack.push(nums[i]);
//                 }
//         }

       
//             int[] ans = new int[stack.size()];
//             for(int i =ans.length-1; i>=0; i--){
//                 ans[i] = stack.pop();
//             }
//              return ans;
        
//     }
// }






/*
NOTES & INTUITION (Stack, compact condition version):
- While loop pops every right-moving top that is strictly SMALLER than |ast|.
- After that, push ast if: stack empty, or ast moves right, or top moves left
  (no collision possible).
- Else if top == -ast -> equal sizes, both explode (pop, don't push).
- Remaining else case (top bigger) -> ast simply dies, nothing to do.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int[] asteroidCollision(int[] asteroids) {
//         Stack<Integer> stack = new Stack<>();

//         for (int ast : asteroids) {
//             while (!stack.isEmpty() && ast < 0 && stack.peek() > 0 && stack.peek() < -ast) {
//                 stack.pop();
//             }
//             if (stack.isEmpty() || ast > 0 || stack.peek() < 0) {
//                 stack.push(ast);
//             } else if (stack.peek() == -ast) {
//                 stack.pop();
//             }
//         }

//         int[] ans = new int[stack.size()];
//         for (int i = stack.size() - 1; i >= 0; i--) {
//             ans[i] = stack.pop();
//         }
//         return ans;
//     }
// }


