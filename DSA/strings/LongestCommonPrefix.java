package DSA.strings;

import java.util.Arrays;

public class LongestCommonPrefix {
    

    /**
     * Write a function to find the longest common prefix string amongst an array of strings.

        If there is no common prefix, return an empty string "".

        

        Example 1:

        Input: strs = ["flower","flow","flight"]
        Output: "fl"
        Example 2:

        Input: strs = ["dog","racecar","car"]
        Output: ""
        Explanation: There is no common prefix among the input strings.

        */
}




/*
NOTES & INTUITION (Sort + compare first and last):
- After lexicographic sort, the first and last strings are the "most different"
  pair; any prefix common to them is common to every string in between.
- So just compare strs[0] and strs[n-1] char by char until mismatch or end.
- Gotcha: no check for empty array (strs[0] would throw); LeetCode guarantees n>=1.
- Time: O(n * L * log n) for the sort (L = string length) + O(L) compare,
  Space: O(1) extra (ignoring sort internals / substring result).
*/
class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        // System.out.println(Arrays.toString(strs));
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        int idx = 0;
        while(idx < s1.length() && idx < s2.length()){
            if(s1.charAt(idx) == s2.charAt(idx)){
                idx++;
            } else {
                break;
            }
        }
        return s1.substring(0, idx);
    }
}


/*
NOTES & INTUITION (Vertical scanning):
- Prefix can't be longer than the shortest string -> find minLength first.
- For each index i, take strs[0].charAt(i) and check every string has the same
  char; first mismatch -> stop, else append to the prefix.
- Handles null/empty input by returning "".
- Note: the HashMap `map` is declared but never used (leftover).
- Time: O(n * minLength) = O(total chars), Space: O(minLength) for the builder.
*/
// class Solution {
//     public String longestCommonPrefix(String[] strs) {
//         if (strs == null || strs.length == 0) {
//             return "";  // Return empty if the input is invalid
//         }

//         HashMap<Character, Integer> map = new HashMap<>();
//         int minLength = Integer.MAX_VALUE;

//         // Find the length of the shortest string
//         for (String str : strs) {
//             minLength = Math.min(minLength, str.length());
//         }

//         StringBuilder prefix = new StringBuilder();

//         // Loop through each character index up to the length of the shortest string
//         for (int i = 0; i < minLength; i++) {
//             char currentChar = strs[0].charAt(i);  // Take the i-th character from the first string
//             boolean isCommon = true;

//             // Check if this character is common in all strings
//             for (String str : strs) {
//                 if (str.charAt(i) != currentChar) {
//                     isCommon = false;
//                     break;
//                 }
//             }

//             if (isCommon) {
//                 prefix.append(currentChar);  // If it's common, add to the result
//             } else {
//                 break;  // Stop if the character is not common at the current index
//             }
//         }

//         return prefix.toString();
//     }
// }


