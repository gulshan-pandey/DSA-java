package DSA.slidingwindow;

public class NumberOfSubstringsContainingAllThreeCharacters {
    
    /*
     * 
     * Given a string s consisting only of characters a, b and c.

        Return the number of substrings containing at least one occurrence of all these characters a, b and c.

        

        Example 1:

        Input: s = "abcabc"
        Output: 10
        Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc", "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again). 
       
       
        Example 2:

        Input: s = "aaacb"
        Output: 3
        Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb", "aacb" and "acb". 
        
        
        Example 3:

        Input: s = "abc"
        Output: 1
 
     * 
     */
}




/*
NOTES & INTUITION (brute force - all substrings):
- Generate every substring s[i..j] and check if it contains 'a', 'b' and 'c'.
- substring() + contains() cost O(n) each -> O(n^3) total -> TLE.
- Easy improvement: keep counts while extending j, and once all 3 are present,
  every longer j is valid too (add n - j and break) -> O(n^2).
- Time: O(n^3), Space: O(n) for the temp substring.
*/
// class Solution {            //brute force gives TLE
//     public int numberOfSubstrings(String s) {
//         int count = 0;
//         for (int i = 0; i < s.length(); i++) {
//             for (int j = i; j < s.length(); j++) {
//                 String temp = s.substring(i, j + 1);
//                 if (temp.contains("a") && temp.contains("b") && temp.contains("c")) {
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
// }



/*
NOTES & INTUITION (sliding window, count by extending to the right end):
- Expand `end`; while window [start..end] has all of a, b, c, it is valid and so is
  every extension [start..end+1], ..., [start..n-1] -> add (n - end) substrings
  that START at `start`.
- Then shrink from the left (start++) and repeat; each start is counted once.
- Key trick: count "at least" windows by adding all extensions at once.
- Time: O(n) (each pointer moves n times), Space: O(1).
*/
// class Solution {
//     public int numberOfSubstrings(String s) {
//         int count = 0;
//         int aCount = 0, bCount = 0, cCount = 0;
//         int start = 0;

//         for (int end = 0; end < s.length(); end++) {
//             char ch = s.charAt(end);
//             if (ch == 'a') {
//                 aCount++;
//             } else if (ch == 'b') {
//                 bCount++;
//             } else if (ch == 'c') {
//                 cCount++;
//             }

//             while (aCount > 0 && bCount > 0 && cCount > 0) {
//                 count += s.length() - end; // All substrings from start to end are valid
//                 char startChar = s.charAt(start);
//                 if (startChar == 'a') {
//                     aCount--;
//                 } else if (startChar == 'b') {
//                     bCount--;
//                 } else if (startChar == 'c') {
//                     cCount--;
//                 }
//                 start++;
//             }
//         }
//         return count;
//     }
// }




/*
NOTES & INTUITION (last seen index - count substrings ENDING at i):
- lastSeen[c] = latest index where char c appeared so far.
- For a substring ending at i to contain a, b, c, its start must be <= the smallest
  of the three last-seen indices (m = min(lastSeen)), otherwise some char is missing.
- Valid starts are 0, 1, ..., m -> exactly (m + 1) substrings end at i. Add that.
- Until all three have appeared (any -1) nothing ends validly at i.
- Example "abc": at i=2, lastSeen = {0,1,2}, min = 0 -> 1 substring ("abc").
- Time: O(n), Space: O(1).
*/
// class Solution {                                   // yet to revise--- not fully understood
//     public int numberOfSubstrings(String s) {
//         int[] lastSeen = {-1, -1, -1};
//         int count = 0;
//         for (int i = 0; i < s.length(); i++) {
//             lastSeen[s.charAt(i) - 'a'] = i;
//             if (lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1) {
//                 count += 1 + Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2]));
//             }
//         }
//         return count;
//     }
// }




/*
NOTES & INTUITION (sliding window with a count array):
- Same as the aCount/bCount/cCount window, but uses charCount[ch - 'a'] so there are
  no if/else chains.
- While the window has all three: add (n - right) valid substrings starting at
  `left`, then shrink left.
- Note: every approach in this file is commented out - no active Solution class.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int numberOfSubstrings(String s) {
//         int count = 0;
//         int[] charCount = {0, 0, 0};  // to store the count of 'a', 'b', 'c'
//         int left = 0;

//         for (int right = 0; right < s.length(); right++) {
//             charCount[s.charAt(right) - 'a']++;
            
//             // When all characters 'a', 'b', 'c' are present in the window
//             while (charCount[0] > 0 && charCount[1] > 0 && charCount[2] > 0) {
//                 // All substrings from left to right are valid
//                 count += s.length() - right;
                
//                 // Shrink the window from the left
//                 charCount[s.charAt(left) - 'a']--;
//                 left++;
//             }
//         }

//         return count;
//     }
// }
 