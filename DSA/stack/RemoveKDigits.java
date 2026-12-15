package DSA.stack;

import java.util.Stack;

public class  RemoveKDigits{
    
    /**
     * Given string num representing a non-negative integer num, and an integer k, return the smallest possible integer after removing k digits from num.

 

        Example 1:

        Input: num = "1432219", k = 3
        Output: "1219"
        Explanation: Remove the three digits 4, 3, and 2 to form the new number 1219 which is the smallest.


        Example 2:

        Input: num = "10200", k = 1
        Output: "200"
        Explanation: Remove the leading 1 and the number is 200. Note that the output must not contain leading zeroes.
        Example 3:

        Input: num = "10", k = 2
        Output: "0"
        Explanation: Remove all the digits from the number and it is left with nothing which is 0.
     */
}



/**
 * the intution is to keep the smaller digit at the start as much as possible
 * this can be done using monotonic stack in increasing order
 * greedy approach fails here
 */
/*
NOTES & INTUITION (monotonic increasing stack, greedy from the left):
- A number is smaller when its LEFTMOST digits are smaller, so while the stack
  top is bigger than the current digit (and k > 0) pop it -> a bigger digit
  in a higher place gets replaced by a smaller one. (This IS a greedy - the
  stack just makes it efficient.)
- num.length() == k -> everything removed -> "0".
- Leading zeros: a '0' is not pushed when the stack is empty.
- EDGE: if k is still > 0 after the scan, the stack is non-decreasing, so the
  largest digits are at the top -> pop the remaining k from the end.
- Empty stack -> "0". Build answer by popping then reverse().
- Time: O(n) (each digit pushed/popped once), Space: O(n).
- Tip: StringBuilder/ArrayDeque as the stack is faster than java.util.Stack.
*/

 
class Solution {
    public String removeKdigits(String num, int k) {
        var stack = new Stack<Character>();
        if(num.length() ==k) return "0";            // remove all the element
        for(int i =0; i<num.length(); i++){
            char elem = num.charAt(i);

            while(!stack.isEmpty() && k > 0 && stack.peek() > elem){
                    stack.pop();
                    k--;
            }
            if(elem=='0'&& stack.isEmpty()){
                continue;
            }else{
                stack.push(elem);
            }
        }

        // If k is still greater than 0, remove the remaining digits from the stack-------EDGE CASE---
        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }

        if(stack.isEmpty()) return "0";
        
        StringBuilder s = new StringBuilder();
        
        while(!stack.isEmpty()) {
            s.append(stack.pop());
        }
        
        return s.reverse().toString();
    }
}


//another approach
/*
NOTES & INTUITION (same monotonic stack, condensed):
- Same pop-while-top-is-bigger logic as above.
- `if (elem != '0' || !stack.isEmpty()) push` = push unless it would be a
  leading zero (De Morgan of the if/continue version).
- No `num.length() == k` shortcut needed: removing everything leaves the
  stack empty -> returns "0" anyway.
- Time: O(n), Space: O(n).
*/

// class Solution {
//     public String removeKdigits(String num, int k) {
//         var stack = new Stack<Character>();
        
//         for(int i = 0; i < num.length(); i++) {
//             char elem = num.charAt(i);
            
//             while(!stack.isEmpty() && k > 0 && stack.peek() > elem) {
//                 stack.pop();
//                 k--;
//             }
            
//             if(elem != '0' || !stack.isEmpty()) {
//                 stack.push(elem);
//             }
//         }
        
//         // If we still have digits to remove, remove them from the end
//         while(k > 0 && !stack.isEmpty()) {
//             stack.pop();
//             k--;
//         }
        
//         if(stack.isEmpty()) return "0";
        
//         StringBuilder s = new StringBuilder();
        
//         while(!stack.isEmpty()) {
//             s.append(stack.pop());
//         }
        
//         return s.reverse().toString();
//     }
// }

