package DSA.stack;
import java.util.Stack;

public class EvaluateReversePolishNotation {
    
    /**
     * You are given an array of strings tokens that represents an arithmetic expression in a Reverse Polish Notation.

        Evaluate the expression. Return an integer that represents the value of the expression.

        Note that:

        The valid operators are '+', '-', '*', and '/'.
        Each operand may be an integer or another expression.
        The division between two integers always truncates toward zero.
        There will not be any division by zero.
        The input represents a valid arithmetic expression in a reverse polish notation.
        The answer and all the intermediate calculations can be represented in a 32-bit integer.
        

        Example 1:

        Input: tokens = ["2","1","+","3","*"]
        Output: 9
        Explanation: ((2 + 1) * 3) = 9
        Example 2:

        Input: tokens = ["4","13","5","/","+"]
        Output: 6
        Explanation: (4 + (13 / 5)) = 6
        Example 3:

        Input: tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]
        Output: 22
        Explanation: ((10 * (6 / ((9 + 3) * -11))) + 17) + 5
        = ((10 * (6 / (12 * -11))) + 17) + 5
        = ((10 * (6 / -132)) + 17) + 5
        = ((10 * 0) + 17) + 5
        = (0 + 17) + 5
        = 17 + 5
        = 22

     */
}



/*
NOTES & INTUITION (Stack of Strings, operator branches):
- RPN: numbers go on the stack; an operator pops 2 operands, applies, pushes.
- Order matters: first pop = RIGHT operand (val2), second pop = LEFT (val1)
  -> val1 - val2, val1 / val2.
- Java int division already truncates toward zero, as required.
- Converting String <-> int on every push/pop is wasteful; storing Integers
  is cleaner (see last version). Pop/convert code is repeated per branch.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int evalRPN(String[] tokens) {
//         Stack<String> stack = new Stack<>();
//         for(String s : tokens){
//             if(s.equals("+") || s.equals("-") ||s.equals("*") ||s.equals("/") ){
//                 if(s.equals("+")){
//                     int val2 = Integer.valueOf(stack.pop());
//                     int val1 = Integer.valueOf(stack.pop());
//                     stack.push(Integer.toString(val1 + val2));
//                     continue;
//                 }else if(s.equals("-")){
//                     int val2 = Integer.valueOf(stack.pop());
//                     int val1 = Integer.valueOf(stack.pop());
//                     stack.push(Integer.toString(val1 - val2));
//                     continue;
//                 }else if(s.equals("*")){
//                     int val2 = Integer.valueOf(stack.pop());
//                     int val1 = Integer.valueOf(stack.pop());
//                     stack.push(Integer.toString(val1 * val2));
//                     continue;
//                 }else{
//                     int val2 = Integer.valueOf(stack.pop());
//                     int val1 = Integer.valueOf(stack.pop());
                    
//                     stack.push(Integer.toString(val1 / val2));
//                     continue;
//                 }
//             }else stack.push(s);
//         }

//         return (Integer.valueOf(stack.pop()));
//     }
// }




/*
NOTES & INTUITION (Stack of Strings, pop once then switch on operator):
- Same algorithm; the two pops are hoisted above the if-chain, removing the
  duplicated code.
- Still pops val2 first (right operand), then val1 (left operand).
- Note: "-11" is a number token, not an operator - equals("-") only matches
  the single minus, so negatives work.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int evalRPN(String[] tokens) {
//         Stack<String> stack = new Stack<>();
//         for(String s : tokens){
//             if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
//                 int val2 = Integer.valueOf(stack.pop());
//                 int val1 = Integer.valueOf(stack.pop());
                
//                 if(s.equals("+")) {
//                     stack.push(Integer.toString(val1 + val2));
//                 } else if(s.equals("-")) {
//                     stack.push(Integer.toString(val1 - val2));
//                 } else if(s.equals("*")) {
//                     stack.push(Integer.toString(val1 * val2));
//                 } else {
//                     stack.push(Integer.toString(val1 / val2));
//                 }
//             } else {
//                 stack.push(s);
//             }
//         }
//         return Integer.valueOf(stack.pop());
//     }
// }





/*
NOTES & INTUITION (Stack<Integer> + switch on token):
- Integers on the stack -> no string conversions; parse only number tokens
  in the default branch.
- + and * are commutative, so stack.pop() + stack.pop() is safe.
- - and / are not: pop the right operand into a variable first
  (subtrahend / divisor), then pop the left one.
- Division truncates toward zero (Java default); no divide-by-zero per problem.
- Time: O(n), Space: O(n).
*/
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        
        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    int subtrahend = stack.pop();
                    stack.push(stack.pop() - subtrahend);
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    int divisor = stack.pop();
                    stack.push(stack.pop() / divisor);
                    break;
                default:
                    stack.push(Integer.valueOf(token));
                    break;
            }
        }
        
        return stack.pop();
    }
}
