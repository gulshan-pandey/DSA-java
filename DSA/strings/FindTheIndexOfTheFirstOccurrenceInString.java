package DSA.strings;

public class FindTheIndexOfTheFirstOccurrenceInString {
    /**
     * 
     * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.

        

        Example 1:

        Input: haystack = "sadbutsad", needle = "sad"
        Output: 0
        Explanation: "sad" occurs at index 0 and 6.
        The first occurrence is at index 0, so we return 0.
        Example 2:

        Input: haystack = "leetcode", needle = "leeto"
        Output: -1
        Explanation: "leeto" did not occur in "leetcode", so we return -1.
     * 
     */
}





/*
NOTES & INTUITION (built-in indexOf):
- String.indexOf(needle) already returns the first index or -1.
- Fine for LeetCode but interviewers usually want the manual version below.
- Time: O(n*m) worst case (naive search internally), Space: O(1).
*/
// class Solution {
//     public int strStr(String haystack, String needle) {
//         return haystack.indexOf(needle);
//     }
// }



/*
NOTES & INTUITION (brute force sliding comparison):
- Try every start i where needle still fits: i <= n - m (avoids index out of bounds).
- Inner loop compares char by char and breaks on first mismatch.
- `j` is declared outside the inner loop so we can check j == needle.length() -> full match.
- Edge cases: empty needle -> 0, haystack shorter than needle -> -1.
- Time: O((n-m+1)*m) worst case, Space: O(1). (KMP would make it O(n+m).)
*/
 class Solution {
    public static int strStr(String haystack, String needle) {
        if (needle == null || needle.isEmpty()) {
            return 0; // Return 0 if needle is empty
        }
        if (haystack == null || haystack.length() < needle.length()) {
            return -1; // Return -1 if haystack is null or shorter than needle
        }



        for(int i =0; i<=haystack.length()-needle.length(); i++){
            int j;
            for(j=0;j<needle.length(); j++){
                if(haystack.charAt(i+j)!= needle.charAt(j)) break;
            }
            if(j==needle.length())return i;
        }

        return -1;
    }
}