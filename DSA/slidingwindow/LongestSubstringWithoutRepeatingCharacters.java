package DSA.slidingwindow;

public class LongestSubstringWithoutRepeatingCharacters {
    
    /*
     * Given a string s, find the length of the longest substring without repeating characters.
     * 
     * 
     * Example 1:

        Input: s = "abcabcbb"
        Output: 3
        Explanation: The answer is "abc", with the length of 3.

        Example 2:

        Input: s = "bbbbb"
        Output: 1
        Explanation: The answer is "b", with the length of 1.
        

        Example 3:

        Input: s = "pwwkew"
        Output: 3
        Explanation: The answer is "wke", with the length of 3.
        Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

     */
}





/*
NOTES & INTUITION (Sliding window + last-seen index map, jump start):
- map stores char -> LAST index it was seen.
- On a repeat, jump start directly to lastIndex + 1 instead of sliding 1 by 1.
- Math.max(start, ...) is crucial: the old occurrence may be BEFORE the current
  window (e.g. "abba": at last 'a', its old index 0 < start 2) -> never move
  start backwards.
- Time: O(n) (single pass), Space: O(min(n, charset)).
*/
// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         HashMap<Character, Integer> map = new HashMap<>();
//         int maxLength = 0;
//         int start = 0;

//         for (int i = 0; i < s.length(); i++) {
//             if (map.containsKey(s.charAt(i))) {
//                 // Update the start index to be the next index after the last occurrence of current character
//                 start = Math.max(start, map.get(s.charAt(i)) + 1);
//             }
//             // Update the map with the current character's index
//             map.put(s.charAt(i), i);
//             // Calculate the length of the current substring and update maxLength if necessary
//             maxLength = Math.max(maxLength, i - start + 1);
//         }

//         return maxLength;
//     }
// }





/*
NOTES & INTUITION (Last-seen index map, measure before jumping):
- Same jump idea, but `idx >= start` replaces Math.max: only a repeat INSIDE
  the current window matters.
- res is updated only when a repeat is found (window = start..right-1, length
  right - start), so the final window must be checked after the loop:
  return Math.max(res, right - start) (right == length there).
- Time: O(n), Space: O(min(n, charset)).
*/
// class Solution {
//    public int lengthOfLongestSubstring(String s) {
//        HashMap<Character, Integer> map = new HashMap<>();
//        int res = 0;
//        int start = 0;
//        int right = 0;
//        char[] arr = s.toCharArray();
//        for (; right < arr.length; right++) {
//            int idx = map.getOrDefault(arr[right], -1);
//            if(idx != -1 && idx>=start){
//                res = Math.max(res,right -1-start+1);
//                start = idx +1;
//            }
//            map.put(arr[right],right);
//        }
//        return Math.max(res,right -1 -start +1);
       
//    }
// }




//hashset approach

/*
NOTES & INTUITION (Sliding window + HashSet):
- Set holds chars of the current window s[left..right].
- New char not in set -> add, update max. Already in set -> remove s[left],
  left++ until the duplicate is gone, then add s[right].
- No max update in the else branch is fine: the shrunk window is never longer
  than one already recorded.
- Time: O(n) (each char added/removed at most once, i.e. up to 2n ops),
  Space: O(min(n, charset)).
*/
// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int n = s.length();
//         int maxLength = 0;
//         Set<Character> charSet = new HashSet<>();
//         int left = 0;
        
//         for (int right = 0; right < n; right++) {
//             if (!charSet.contains(s.charAt(right))) {
//                 charSet.add(s.charAt(right));
//                 maxLength = Math.max(maxLength, right - left + 1);
//             } else {
//                 while (charSet.contains(s.charAt(right))) {
//                     charSet.remove(s.charAt(left));
//                     left++;
//                 }
//                 charSet.add(s.charAt(right));
//             }
//         }
        
//         return maxLength;
//     }
// }







// map.size() == right - left + 1   approach


/*
NOTES & INTUITION (Frequency map, distinct count == window size):
- A window has no repeats iff (#distinct chars) == (window length), i.e.
  map.size() == right - left + 1.
- If map.size() < window length there is a duplicate -> shrink from the left,
  decrement counts and remove keys at 0.
- Generic "count distinct" template (same as K-distinct problems).
- Note: the comment "update its index" is misleading - map stores counts here.
- Time: O(n), Space: O(min(n, charset)).
*/
// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         HashMap<Character, Integer> map = new HashMap<>();
//         int maxLength = 0;
//         int left = 0;

//         for (int right = 0; right < s.length(); right++) {
//             // Add the current character to the map or update its index
//             map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0) + 1);

//             // Shrink the window from the left until the window size equals the number of distinct characters
//             while (map.size() < right - left + 1) {
//                 char leftChar = s.charAt(left);
//                 map.put(leftChar, map.get(leftChar) - 1);
//                 if (map.get(leftChar) == 0) {
//                     map.remove(leftChar);
//                 }
//                 left++;
//             }

//             // Update maxLength if the current window is larger
//             maxLength = Math.max(maxLength, right - left + 1);
//         }

//         return maxLength;
//     }
// }


