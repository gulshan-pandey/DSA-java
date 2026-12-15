package DSA.strings;

public class RotateString {
    /**
     * Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.

        A shift on s consists of moving the leftmost character of s to the rightmost position.

        For example, if s = "abcde", then it will be "bcdea" after one shift.
        

        Example 1:

        Input: s = "abcde", goal = "cdeab"
        Output: true


        Example 2:

        Input: s = "abcde", goal = "abced"
        Output: false
     * 
     */
}




/*
NOTES & INTUITION (s + s contains goal):
- Every rotation of s appears as a substring of s+s
  (e.g. "abcdeabcde" contains "cdeab").
- Length check first is required: otherwise a shorter goal like "bc" would
  wrongly match.
- Time: O(n^2) worst case for contains() (O(n) with KMP), Space: O(n) for s+s.
*/
class Solution {
    public boolean rotateString(String s, String goal) {
        if(goal.length()!=s.length()) return false;
        String str = s+s;
        return str.contains(goal);
    }
}
