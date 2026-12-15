package DSA.stack;

import java.util.Stack;

public class DailyTemperatures {
    
    /*
     * 
     * Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.

 

        Example 1:

        Input: temperatures = [73,74,75,71,69,72,76,73]
        Output: [1,1,4,2,1,1,0,0]
        Example 2:

        Input: temperatures = [30,40,50,60]
        Output: [1,1,1,0]
        Example 3:

        Input: temperatures = [30,60,90]
        Output: [1,1,0]
     */
}




/*
NOTES & INTUITION (Monotonic decreasing stack, left -> right):
- Stack holds INDICES of days still waiting for a warmer day; their temps
  are decreasing from bottom to top.
- When today is warmer than the top, today is the answer for that day:
  pop it and set ans[idx] = i - idx. Repeat, then push today.
- Strictly less (<) so equal temps keep waiting.
- Days left in the stack at the end keep the default 0.
- Time: O(n) (each index pushed/popped once), Space: O(n).
*/
class Solution {
    public int[] dailyTemperatures(int[] nums) {
        int n= nums.length;
        int [] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i =0; i<nums.length; i++){
            while(!stack.isEmpty() && nums[stack.peek()]< nums[i]){
                int temp = stack.pop();
                ans[temp] = i- temp;
            }
            stack.push(i);
        }
        return ans;
        }
    }




/*
NOTES & INTUITION (Next greater element, right -> left):
- Traverse from the end; stack keeps indices of candidate warmer days.
- Pop every index with temp <= today (they can never be the answer for
  today or anything to the left, since today is closer and at least as warm).
- Top of stack (if any) is the next warmer day -> arr[i] = top - i.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int[] dailyTemperatures(int[] nums) {
        
//         Stack<Integer> stack = new Stack<>();
//         int n = nums.length;
//         int [] arr = new int[n];
        
//         for (int i = n - 1; i >= 0; i--) {
//             while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
//                 stack.pop(); 
//             }
            
//             if (!stack.isEmpty()) {
//                 arr[i] = stack.peek()-i; 
//             }
            
//             stack.push(i); 
//         }

//         return arr;
      
//     }
// }



// most efficient approach which is using the array instead of stack by doing the same operartion as stack using the counter variable to keep track of the top of the stack 


/*
NOTES & INTUITION (Array as stack):
- Same left -> right monotonic stack, but an int[] + `counter` (top index)
  replaces java.util.Stack (which is synchronized and boxes Integers).
- counter = -1 means empty; push = st[++counter], pop = counter--.
- Time: O(n), Space: O(n) - same big-O, much smaller constant.
*/
// class Solution {
//     public int[] dailyTemperatures(int[] t) {
//         int [] st = new int[t.length];
//         int[] ans = new int[t.length];
//         int counter = -1;
//         for(int i =0; i<t.length; i++){
//             while(counter>=0 && t[st[counter]]<t[i]){
//                 int val = st[counter];
//                 counter--;
//                 ans[val] = i-val;
//             }
//             counter++;
//             st[counter]=i;
//         }

//         return ans;
//     }
// }