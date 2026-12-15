package DSA.stack;
import java.util.Stack;

public class validParenthesis {
    
}


/*
NOTES & INTUITION (Stack of open brackets):
- Push every opening bracket. For a closing bracket the most recent unmatched
  opener (stack top) MUST be its matching type (LIFO = proper nesting).
- Closing bracket with empty stack -> false (nothing to match).
- At the end the stack must be empty (no unclosed openers), e.g. "((" -> false.
- Quick reject possible: odd length -> false.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public boolean isValid(String s) {
//         Stack<Character> stack = new Stack<>();

//         for (char c : s.toCharArray()) {

//             if (c == '(' || c == '{' || c == '[') {
//                 stack.push(c);
//             } else {
//                 if (stack.isEmpty()) {
//                     return false;
//                 }
                
//                 char top = stack.pop();
//                 if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
//                     return false;
//                 }
//             }
//         }
        
//         return stack.isEmpty();
//     }
// }



// another approach


/*
NOTES & INTUITION (Same stack logic, index-based loop):
- Identical algorithm; iterates with charAt(i) instead of toCharArray(), which
  avoids copying the string into a new char array.
- Alternative trick: on an opener push its EXPECTED closer, then on a closer just
  check stack.pop() == c.
- ArrayDeque is generally preferred over the legacy synchronized Stack.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public boolean isValid(String s) {
//         Stack<Character> stack = new Stack<>();

//         for (int i = 0; i < s.length(); i++) {
//             char current = s.charAt(i);

//             if (current == '(' || current == '{' || current == '[') {
//                 stack.push(current);
//             } else {
//                 if (stack.isEmpty()) {
//                     return false;
//                 }
                
//                 char top = stack.pop();
//                 if ((current == ')' && top != '(') || (current == '}' && top != '{') || (current == ']' && top != '[')) {
//                     return false;
//                 }
//             }
//         }
        
//         return stack.isEmpty();
//     }
// }

