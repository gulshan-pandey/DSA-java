package DSA.stack;

import java.util.*;

public class NextGreaterElementI {
    
    /*
     * 
        The next greater element of some element x in an array is the first greater element that is to the right of x in the same array.

        You are given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.

        For each 0 <= i < nums1.length, find the index j such that nums1[i] == nums2[j] and determine the next greater element of nums2[j] in nums2. If there is no next greater element, then the answer for this query is -1.

        Return an array ans of length nums1.length such that ans[i] is the next greater element as described above.

                    
            Example 1:

            Input: nums1 = [4,1,2], nums2 = [1,3,4,2]
            Output: [-1,3,-1]
            Explanation: The next greater element for each value of nums1 is as follows:
            - 4 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.
            - 1 is underlined in nums2 = [1,3,4,2]. The next greater element is 3.
            - 2 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.

            
            Example 2:

            Input: nums1 = [2,4], nums2 = [1,2,3,4]
            Output: [3,-1]
            Explanation: The next greater element for each value of nums1 is as follows:
            - 2 is underlined in nums2 = [1,2,3,4]. The next greater element is 3.
            - 4 is underlined in nums2 = [1,2,3,4]. There is no next greater element, so the answer is -1.


     * 
     */
}




// iterates through the array in reverse order to find the next greater element for each element using a stack. If no greater element is found, it stores a default value (like the array length) or -1 in the result array.


/*
NOTES & INTUITION (monotonic stack, right -> left + HashMap):
- Precompute NGE for every value of nums2, store value -> NGE in a map, then answer
  each nums1 query in O(1) via map lookup (works because values are distinct).
- Scan nums2 from the END; stack holds elements to the right in decreasing order.
- Pop while top <= current: those can't be NGE for current (or anything further left,
  since current blocks them). Remaining top = NGE, empty stack -> -1.
- Push current every time (it may be NGE for elements on its left).
- The first if(stack.isEmpty()) branch is redundant - the else branch handles it too.
- Time: O(n + m), Space: O(n) for map + stack.
*/
// class Solution {                // O(n+m)
//     public int[] nextGreaterElement(int[] nums1, int[] nums2) {

//         int [] answer = new int[nums1.length];
//         int index =0;

//         HashMap<Integer,Integer> map = new HashMap<>();

//         Stack<Integer> stack = new Stack<>();
//         // int [] ans = new int[nums2.length];        //can also be put in array
//         for(int i=nums2.length-1; i>=0;i--){
//             if(stack.isEmpty()){
//                 // ans[i]=-1;
//                 map.put(nums2[i],-1);
//                 stack.push(nums2[i]);
//             }else{
//                 while(stack.size()>0&&stack.peek()<=nums2[i]){               //remember this "<=" plays crucial role here bcz in n--> 0 order we cannot pop the {stack().peek<num()} (else 2 same greatest elements will suffer from this) , this will cause problem to find the nge of the two same greatest element 
//                     stack.pop();
//                 }
//                 if(stack.isEmpty()){
//                     // ans[i]=-1;
//                     map.put(nums2[i],-1);           //means the stack is empty so no element is greater than the current element
//                 } else {
//                     // ans[i]= stack.peek()         // means the max number is on the top of stack
//                     map.put(nums2[i],stack.peek());
//                 };
//                 stack.push(nums2[i]);               //pushing the element anyway            
//             }
//         }

//           for(int elem : nums1){
//             answer[index++]= map.get(elem);
            
//           }

//         System.out.println(map);
//         return answer;
//     }
    
// }




//Another implementation of monotonic stack


/*
NOTES & INTUITION (monotonic decreasing stack, left -> right):
- Scan nums2 from the START; stack holds elements still WAITING for their NGE,
  in decreasing order.
- When current num > top, current is the first greater element to the right of top
  -> pop and record map[top] = num. Repeat while that holds.
- Strict `<` here: equal elements are not "greater", so they stay waiting.
- Whatever remains in the stack at the end has no NGE -> map to -1.
- Answer nums1 via map lookups (values are distinct, so value works as a key).
- Time: O(n + m), Space: O(n).
*/
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];  // Array to store the result
        HashMap<Integer, Integer> map = new HashMap<>();  // Hash table to store next greater elements
        Stack<Integer> stack = new Stack<>();  // Stack to keep track of elements in a decreasing order

        // Traverse nums2 using the Monotonic Stack technique
        for (int num : nums2) {
            // Ensure the stack remains decreasing; pop elements from the stack that are smaller
            // than the current element because the current element is the next greater element for them
            while (!stack.isEmpty() && stack.peek() <num) {                 //remember this "<" plays crucial role here bcz in 0->n order we cannot pop the stack().peek<=num , this will cause problem to find the nge of the popped element {also the same elements may have future greater element so preserve them, dont pop them... thats is entirely opposite to the n --->0 case}
                map.put(stack.pop(), num);
            }
            // Push the current element onto the stack
            stack.push(num);
        }

        // For any remaining elements in the stack, there is no greater element, so map to -1
        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }

        // Populate the result array using the map
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }

        return result;
    }
}









//brute force


/*
NOTES & INTUITION (brute force, nested loops):
- For each nums1[i], scan nums2 from the start; once nums1[i] is `found`, the next
  value greater than it is the answer.
- res defaults to 0, so leftover zeros are converted to -1 at the end.
- Gotcha: the 0 -> -1 trick is only safe because constraints say values >= 0 and
  an NGE can never be 0 (it must be > some non-negative number).
- Time: O(m * n), Space: O(1) extra (besides output).
*/
// class Solution {
//     public int[] nextGreaterElement(int[] nums1, int[] nums2) {
//         int [] res = new int[nums1.length];
//         boolean found =false;

//         for(int i =0; i<nums1.length;i++){
//             found =false;
//             for(int j =0; j<nums2.length;j++){
//                 if(nums1[i]==nums2[j]){
//                     found =true;
//                 }
//                 if(found && nums2[j]> nums1[i]){
//                     res[i]=nums2[j];
//                     break;
//                 }
//             }
//         }

//         for(int i=0; i<res.length; i++){
//             if(res[i]==0){
//                 res[i]=-1;
//             }
//         }
//         return res;
//     }

// }





//better than brute force


/*
NOTES & INTUITION (index map + linear scan):
- Store value -> index of nums2 in a HashMap, so for each nums1[i] we jump straight
  to its position and scan only to the right (skips the "find it first" part).
- First nums2[j] > nums1[i] is the answer; leftover 0s become -1 (same trick as above).
- Still worst case O(m * n) (e.g. decreasing nums2), but faster in practice.
- Space: O(n) for the index map.
*/
// class Solution {                    //  O(m×n)
//     public int[] nextGreaterElement(int[] nums1, int[] nums2) {
//         int [] res = new int[nums1.length];     //the length of the result array and the nums1 will be the same
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i=0;i<nums2.length; i++){
//             map.put(nums2[i],i);
//         }
//         for(int i=0;i<nums1.length; i++){
//             for(int j =map.get(nums1[i])+1; j<nums2.length;j++){
             
//                 if( nums2[j]> nums1[i]){
//                     res[i]=nums2[j];
//                     break;
//                 }
//             }
//         }

//         for(int i=0; i<res.length; i++){
//             if(res[i]==0){
//                 res[i]=-1;
//             }
//         }
//         return res;
//     }

// }


