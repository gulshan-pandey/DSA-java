package DSA.twopointers;
public class IsSubsequence {
    
    /**
     * 
     * Given two strings s and t, return true if s is a subsequence of t, or false otherwise.

        A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).

        

        Example 1:

        Input: s = "abc", t = "ahbgdc"
        Output: true
        Example 2:

        Input: s = "axc", t = "ahbgdc"
        Output: false
     */
}





/*
NOTES & INTUITION (For each char of s, scan forward in t):
- `i` is a shared pointer into t that only moves forward, so order is preserved.
- For each ch of s, advance i until t[i] == ch, then len-- and stop (break).
- `len` counts chars of s still unmatched; len == 0 -> every char matched in order.
- If a char is never found, i hits the end and later chars can't match -> len > 0 -> false.
- s empty -> len = 0 -> true.
- Time: O(n + m) (i moves over t once), Space: O(n) for toCharArray.
*/
class Solution {
    public boolean isSubsequence(String s, String t) {
        int len = s.length();
        int i=-1;
        for(char ch : s.toCharArray()){

            while(i<t.length()-1 && len>0){
                i++;
                if(ch==t.charAt(i)){
                    len--;
                    break;
                }
            }
        }
        return len==0? true: false;
    }
}



// straight forward code

/*
NOTES & INTUITION (Two pointers):
- si over s, ti over t. ti always moves; si moves only on a match.
- Greedy: matching the earliest possible char in t never hurts later matches.
- Answer: si reached s.length() -> all chars of s found in order.
- Time: O(m) where m = t.length(), Space: O(1).
- Follow-up (many s queries): store index lists per char of t + binary search.
*/
// class Solution {
//     public boolean isSubsequence(String s, String t) {
//         int si=0;
//         int ti=0;
        
//         while(si<s.length() && ti<t.length()){
//             if(s.charAt(si)==t.charAt(ti)) si++;
//             ti++;
//         }
//         return si==s.length();
//     }
// }