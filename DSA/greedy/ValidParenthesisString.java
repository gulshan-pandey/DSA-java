package DSA.greedy;

public class ValidParenthesisString {
    
    /**
     * Given a string s containing only three types of characters: '(', ')' and '*', return true if s is valid.

        The following rules define a valid string:

        Any left parenthesis '(' must have a corresponding right parenthesis ')'.
        Any right parenthesis ')' must have a corresponding left parenthesis '('.
        Left parenthesis '(' must go before the corresponding right parenthesis ')'.
        '*' could be treated as a single right parenthesis ')' or a single left parenthesis '(' or an empty string "".
        

        Example 1:

        Input: s = "()"
        Output: true
        Example 2:

        Input: s = "(*)"
        Output: true
        Example 3:

        Input: s = "(*))"
        Output: true
     */
}




// Using DP


/*
NOTES & INTUITION (Recursion + memoization on (idx, open)):
- State = (current index, number of unmatched '(' so far). '(' -> open+1,
  ')' -> open-1 (only if open > 0), '*' -> try all 3: '(' , ')' , empty.
- Valid only if at the end open == 0. Memo t[idx][open]: -1 unknown, 1 true, 0 false.
- open never exceeds idx, so an n x n table is enough.
- Needs `import java.util.Arrays;` if uncommented.
- Time: O(n^2) states * O(1), Space: O(n^2) memo + O(n) recursion stack.
*/
// class Solution {
//     public boolean checkValidString(String s) {
//         int n = s.length();
//         int[][] t = new int[n][n];
//         for (int[] row: t) {
//             Arrays.fill(row, -1);
//         }
//         return isValidString(0, 0, s, t);
//     }

//     private boolean isValidString(int idx, int open, String str, int[][] t) {
//         if (idx == str.length()) {
//             return (open == 0);
//         }
//         if (t[idx][open] != -1) {
//             return t[idx][open] == 1;
//         }
//         boolean isValid = false;
//         if (str.charAt(idx) == '*') {
//             isValid |= isValidString(idx + 1, open + 1, str, t);
//             if (open > 0) {
//                 isValid |= isValidString(idx + 1, open - 1, str, t);
//             }
//             isValid |= isValidString(idx + 1, open, str, t);
//         } else {
//             if (str.charAt(idx) == '(') {
//                 isValid = isValidString(idx + 1, open + 1, str, t);
//             } else if (open > 0) {
//                 isValid = isValidString(idx + 1, open - 1, str, t);
//             }
//         }
//         t[idx][open] = isValid ? 1 : 0;
//         return isValid;
//     }
// }




//Optimized


/*
NOTES & INTUITION (Greedy range of possible open counts [min, max]):
- min = fewest open '(' possible (every '*' used as ')'), max = most possible
  (every '*' used as '(').  '(' -> both +1, ')' -> both -1, '*' -> min-1, max+1.
- max < 0 -> even treating all '*' as '(' can't cover the ')' -> false.
- min < 0 -> clamp to 0 (we never actually need a negative count; that '*' becomes empty).
- End: valid iff min == 0 (some choice closes everything).
- Time: O(n), Space: O(1) -> best approach.
*/
// class Solution {
//     public boolean checkValidString(String s) {

//         int min =0;
//         int max =0;

//         for(char i : s.toCharArray()){
//             if(i==')'){
//                 min--;
//                 max--;
//                 if(max< 0) return false;
//             }else if(i=='('){
//                 min++;
//                 max++;
//             }else{
//                     min--;
//                     max++;
//             }
//             if(min<0) min=0;
//         }

//         return min == 0;
//     }
// }




// Another Simplified approach

/*
NOTES & INTUITION (Two passes: left->right and right->left):
- L->R: treat '*' as '(' ; if open ever < 0 there are too many ')' -> false.
- R->L: treat '*' as ')' ; if close ever < 0 there are too many '(' -> false.
- Passing both means every ')' can be matched from the left and every '(' from the right.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean checkValidString(String s) {
//         int open = 0;
//         int close = 0;
//         int n = s.length();
        
//         // Left to Right - Check Open Brackets
//         for (int i = 0; i < n; i++) {
//             if (s.charAt(i) == '(' || s.charAt(i) == '*') {
//                 open++;
//             } else {
//                 open--;
//             }
                
//             if (open < 0) {
//                 return false;
//             }
//         }

//         // Right to Left - Check Close Brackets
//         for (int i = n - 1; i >= 0; i--) {
//             if (s.charAt(i) == ')' || s.charAt(i) == '*') {
//                 close++;
//             } else {
//                 close--;
//             }
            
//             if (close < 0) {
//                 return false;
//             }
//         }
        
//         return true;
//     }
// }







// using stack


/*
NOTES & INTUITION (Two stacks of INDICES: '(' and '*'):
- On ')': match with a '(' first (prefer real brackets), else with a '*', else false.
- Leftover '(' must each be closed by a '*' that comes AFTER it -> compare the
  stack tops' indices; openSt.peek() > asterisksSt.peek() -> that '(' can't close.
- Indices (not chars) are stored exactly so this order check is possible.
- Needs `import java.util.Stack;` if uncommented.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public boolean checkValidString(String s) {
//         Stack<Integer> openSt = new Stack<>();
//         Stack<Integer> asterisksSt = new Stack<>();

//         for (int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);

//             if (ch == '(') {
//                 openSt.push(i);
//             } else if (ch == '*') {
//                 asterisksSt.push(i);
//             } else {
//                 if (!openSt.isEmpty()) {
//                     openSt.pop();
//                 } else if (!asterisksSt.isEmpty()) {
//                     asterisksSt.pop();
//                 } else {
//                     return false;
//                 }
//             }
//         }

//         // This post processing will be required for cases like - "*(())(*"
//         while (!openSt.isEmpty() && !asterisksSt.isEmpty()) {
//             if (openSt.peek() > asterisksSt.peek()) {
//                 return false;
//             }
//             openSt.pop();
//             asterisksSt.pop();
//         }

//         return openSt.isEmpty();
//     }
// }