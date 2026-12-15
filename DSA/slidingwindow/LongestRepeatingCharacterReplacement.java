package DSA.slidingwindow;
public class LongestRepeatingCharacterReplacement {
    /*
     * 
     * You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

        Return the length of the longest substring containing the same letter you can get after performing the above operations.

        

        Example 1:

        Input: s = "ABAB", k = 2
        Output: 4
        Explanation: Replace the two 'A's with two 'B's or vice versa.


        Example 2:

        Input: s = "AABABBA", k = 1
        Output: 4
        Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
        The substring "BBBB" has the longest repeating letters, which is 4.
        There may exists other ways to achieve this answer too.
     * 
     */

}




//the idea is to keep iterating through the string and put there Chars and there frequency on the hashmap and findout the highest frequency and substract it from the current size of the string

/*
NOTES & INTUITION (Sliding window + HashMap freq, non-shrinking window):
- A window is valid if (windowLen - countOfMostFrequentChar) <= k, i.e. the
  chars we must replace fit in k operations.
- mostFreq is never decreased when shrinking. That's OK: the answer only grows
  when a window with a bigger mostFreq appears, so a stale (too high) mostFreq
  just keeps the window size constant (slides) instead of growing.
- Uses `if` instead of `while`: window shrinks by at most 1 per step, so it
  slides rather than shrinks - still gives the correct max length.
- Time: O(n), Space: O(26) -> O(1).
*/
// class Solution {
//     public int characterReplacement(String s, int k) {
//         int start = 0;
//         int maxLen = 0;
//         int mostFreq = 0;
//         HashMap<Character, Integer> map = new HashMap<>();

//         for (int end = 0; end < s.length(); end++) {
//             char endChar = s.charAt(end);
//             map.put(endChar, map.getOrDefault(endChar, 0) + 1);
//             mostFreq = Math.max(mostFreq, map.get(endChar));

//             if (end - start + 1 - mostFreq > k) {
//                 char startChar = s.charAt(start);
//                 map.put(startChar, map.get(startChar) - 1);
//                 start++;
//             }

//             maxLen = Math.max(maxLen, end - start + 1);

//         }
//         return maxLen;

//     }
// }




// the idea is same but the data structure is different

/*
NOTES & INTUITION (Sliding window + int[26] count array):
- Same idea: replacements needed = windowLen - maxCount; keep it <= k.
- int[26] indexed by (c - 'A') is faster/lighter than a HashMap (only
  uppercase letters per constraints).
- `while` here instead of `if`; with the never-decreasing maxCount it still
  runs at most once per step in practice. maxCount is not recomputed on shrink
  (intentional - see note above).
- Time: O(n), Space: O(1).
*/
class Solution {
    public int characterReplacement(String s, int k) {
        int start = 0;
        int maxLength = 0;
        int maxCount = 0;
        int[] count = new int[26];

        for (int end = 0; end < s.length(); end++) {
            count[s.charAt(end) - 'A']++;
            maxCount = Math.max(maxCount, count[s.charAt(end) - 'A']);

            while (end - start + 1 - maxCount > k) {
                count[s.charAt(start) - 'A']--;
                start++;
            }

            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }
}

