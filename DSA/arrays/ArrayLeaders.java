package DSA.arrays;

public class ArrayLeaders {
    
    /*
     * Given an array arr of n positive integers, your task is to find all the leaders in the array. An element of the array is considered a leader if it is greater than all the elements on its right side or if it is equal to the maximum element on its right side. The rightmost element is always a leader.

        Examples

        Input: n = 6, arr[] = {16,17,4,3,5,2}
        Output: 17 5 2
        Explanation: Note that there is nothing greater on the right side of 17, 5 and, 2.

        Input: n = 5, arr[] = {10,4,2,4,1}
        Output: 10 4 4 1
        Explanation: Note that both of the 4s are in output, as to be a leader an equal element is also allowed on the right. side
        
        Input: n = 4, arr[] = {5, 10, 20, 40} 
        Output: 40
        Explanation: When an array is sorted in increasing order, only the rightmost element is leader.
        
        Input: n = 4, arr[] = {30, 10, 10, 5} 
        Output: 30 10 10 5
        Explanation: When an array is sorted in non-increasing order, all elements are leaders

     */
}



// Most optimal

/*
NOTES & INTUITION (scan from the right, keep running max):
- A leader must be >= everything to its right -> walk right to left keeping
  `max` = largest element seen so far on the right.
- Last element is always a leader (added first).
- `max <= arr[i]` (not <) because an element EQUAL to the right max also counts.
- Leaders are collected right-to-left, so Collections.reverse gives original order.
- Time: O(n), Space: O(1) extra (besides the output list).
*/
// class Solution {
//     // Function to find the leaders in the array.
//     static ArrayList<Integer> leaders(int n, int arr[]) {
//         // Your code here
       
//         var res = new ArrayList<Integer>();
//         int max = arr[n-1];
        
//         res.add(max);
        
//         for(int i = n-2; i>=0; i--){
//             if(max<=arr[i]){
//                 max= arr[i];
//                 res.add(arr[i]);
//             }
//         }
        
//         Collections.reverse(res);
//         return res;
        
//     }
// }





// by using stack for find next greater element

/*
NOTES & INTUITION (monotonic stack, Next Greater Element):
- An element is a leader iff it has NO strictly greater element to its right.
- Classic NGE: traverse right to left, pop while stack top <= arr[i]; whatever
  remains on top is the next greater; empty stack -> ans[i] = -1 -> leader.
- Popping `<=` makes equal elements not count as "greater" -> equals stay leaders.
- Caveat: -1 is used as the "no greater" marker; fine here since inputs are positive.
- Overkill vs the running-max approach but good NGE practice.
- Time: O(n) amortized (each element pushed/popped once), Space: O(n).
*/
// class Solution {
//     // Function to find the leaders in the array.
//     static ArrayList<Integer> leaders(int n, int arr[]) {
//         var stack = new Stack<Integer>();
//         var list = new ArrayList<Integer>();
//         int [] ans = new int[n];
        
        
//         stack.push(arr[n-1]);
//         ans[n-1]=-1;
        
//         for(int i=n-2; i>=0; i--){
//             while(!stack.isEmpty()&&stack.peek()<=arr[i]){
//                 stack.pop();
//             }
            
            
//             if(stack.isEmpty()) ans[i]=-1;
//             else ans[i]=stack.peek();
            
//             stack.push(arr[i]);
//         }
        
        
//         for(int j=0; j<ans.length; j++){
//             if(ans[j]==-1) list.add(arr[j]);
            
//         }
        
//         return list;
        
//     }
// }    