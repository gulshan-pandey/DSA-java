package DSA.stack;
public class RemovingStarsFromAString {
    
    /**
     * You are given a string s, which contains stars *.

        In one operation, you can:

        Choose a star in s.
        Remove the closest non-star character to its left, as well as remove the star itself.
        Return the string after all stars have been removed.

        Note:

        The input will be generated such that the operation is always possible.
        It can be shown that the resulting string will always be unique.
        

        Example 1:

        Input: s = "leet**cod*e"
        Output: "lecoe"
        Explanation: Performing the removals from left to right:
        - The closest character to the 1st star is 't' in "leet**cod*e". s becomes "lee*cod*e".
        - The closest character to the 2nd star is 'e' in "lee*cod*e". s becomes "lecod*e".
        - The closest character to the 3rd star is 'd' in "lecod*e". s becomes "lecoe".
        There are no more stars, so we return "lecoe".


        Example 2:
        
        Input: s = "erase*****"
        Output: ""
        Explanation: The entire string is removed, so we return an empty string.
        */
        
        
    }




    // Using stacks

/*
NOTES & INTUITION (Stack):
- A star deletes the closest char to its LEFT = the most recently kept char
  -> LIFO -> stack: push letters, pop on '*'.
- Remaining stack (bottom->top) is the answer; popping gives it reversed, so
  reverse at the end.
- Caveats: raw `new Stack()` (no <Character>), and `temp += stack.pop()` in a
  loop is O(n^2) string concatenation - use StringBuilder.
- Problem guarantees a char always exists for each star (no empty pop).
- Time: O(n) (+ O(n^2) from the String +=), Space: O(n).
*/
    
// class Solution {
//     public String removeStars(String s) {
        
//         var stack = new Stack();
//         for(char ch : s.toCharArray()){
//             if(ch=='*') stack.pop();
//             else stack.push(ch);
//         }

//         String temp = "";
//         while(!stack.isEmpty()){
//             temp+=stack.pop();
//         }

//         return new StringBuilder(temp).reverse().toString();
//     }
// }





// optimized approach

/*
NOTES & INTUITION (StringBuilder as the stack):
- StringBuilder works as a stack: append = push, deleteCharAt(len-1) = pop.
- No reverse needed since the builder is already in the correct order.
- deleteCharAt at the END is O(1) (no shifting).
- Time: O(n), Space: O(n).
*/

class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        for ( char c: s.toCharArray()){
            if (c != '*'){
                sb.append(c);
            }else{
                sb.deleteCharAt(sb.length()-1);
            }
        }
        return sb.toString();
    }
}



/*
NOTES & INTUITION (scan right -> left with a skip counter):
- Going backwards, every '*' means "skip the next letter I see" -> count++.
- A letter with count > 0 is deleted (count--); otherwise it survives -> append.
- Survivors are collected in reverse order -> reverse() at the end.
- Same idea as the "backspace string compare" trick.
- Time: O(n), Space: O(n) for the output.
*/
// class Solution {
//     public String removeStars(String s) {
//         int count = 0, len = s.length();
//         StringBuilder sb = new StringBuilder();
//         for (int i = len - 1; i >= 0; i--) {
//             if (s.charAt(i) != '*') {
//                 if (count > 0) {
//                     count--;
//                 } else {
//                     sb.append(s.charAt(i));
//                 }
//             } else {
//                 count++;
//             }
//         }
//         return sb.reverse().toString();
//     }
// }




