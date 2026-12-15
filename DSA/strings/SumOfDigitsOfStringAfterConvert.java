package DSA.strings;

public class SumOfDigitsOfStringAfterConvert {
    /**
     * You are given a string s consisting of lowercase English letters, and an integer k.

        First, convert s into an integer by replacing each letter with its position in the alphabet (i.e., replace 'a' with 1, 'b' with 2, ..., 'z' with 26). Then, transform the integer by replacing it with the sum of its digits. Repeat the transform operation k times in total.

        For example, if s = "zbax" and k = 2, then the resulting integer would be 8 by the following operations:

            Convert: "zbax" ➝ "(26)(2)(1)(24)" ➝ "262124" ➝ 262124
            Transform #1: 262124 ➝ 2 + 6 + 2 + 1 + 2 + 4 ➝ 17
            Transform #2: 17 ➝ 1 + 7 ➝ 8

        Return the resulting integer after performing the operations described above.

        

        Example 1:

        Input: s = "iiii", k = 1
        Output: 36
        Explanation: The operations are as follows:
        - Convert: "iiii" ➝ "(9)(9)(9)(9)" ➝ "9999" ➝ 9999
        - Transform #1: 9999 ➝ 9 + 9 + 9 + 9 ➝ 36
        Thus the resulting integer is 36.



        Example 2:

        Input: s = "leetcode", k = 2
        Output: 6
        Explanation: The operations are as follows:
        - Convert: "leetcode" ➝ "(12)(5)(5)(20)(3)(15)(4)(5)" ➝ "12552031545" ➝ 12552031545
        - Transform #1: 12552031545 ➝ 1 + 2 + 5 + 5 + 2 + 0 + 3 + 1 + 5 + 4 + 5 ➝ 33
        - Transform #2: 33 ➝ 3 + 3 ➝ 6
        Thus the resulting integer is 6.


        
        Example 3:

        Input: s = "zbax", k = 2
        Output: 8

     */
}

/*
NOTES & INTUITION (Simulation with StringBuilder):
- Convert: each letter -> (ch - 'a' + 1), appended as digits. Keep it as a STRING,
  the number can have up to 2*len digits -> way too big for int/long.
- Transform k times: sum the digits, then rebuild the string from the sum.
- After the 1st transform the number is tiny (<= 9 * 200), so later rounds are cheap.
- Possible shortcut: do the 1st digit-sum directly while converting (value/10 + value%10).
- Time: O(n + k * digits), Space: O(n) for the string.
*/
class Solution {
    public int getLucky(String s, int k) {
        // Convert each character in the string to its 1-based alphabetical position
        StringBuilder str = new StringBuilder();
        for(char ch : s.toCharArray()){
            int value = ch - 'a' + 1; // Convert 'a' -> 1, 'b' -> 2, ..., 'z' -> 26
            str.append(value);
        }
        
        // Convert the string to a number and calculate the sum of digits k times
        int sum = 0;
        for(int i = 0; i < k; i++) {
            sum = 0;
            for(char ch : str.toString().toCharArray()){
                sum += Character.getNumericValue(ch);
            }
            str = new StringBuilder(Integer.toString(sum));
        }
        
        return sum;
    }
}
