package DSA.slidingwindow;

import java.util.HashMap;

public class MinimumWindowSubstring {
    
    /*
     * Given two strings s and t of lengths m and n respectively, 
     * return the minimum window substring of s such that every character in t (including duplicates) is included in the window.
     * If there is no such substring, return the empty string "".



        

        Example 1:

        Input: s = "ADOBECODEBANC", t = "ABC"
        Output: "BANC"
        Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.



        Example 2:

        Input: s = "a", t = "a"
        Output: "a"
        Explanation: The entire string s is the minimum window.



        Example 3:

        Input: s = "a", t = "aa"
        Output: ""
        Explanation: Both 'a's from t must be included in the window.
        Since the largest window of s only has one 'a', return empty string.
 
     */
}






/*
NOTES & INTUITION (sliding window + "need" map + matched count):
- map[ch] = how many more of ch the window still NEEDS (starts with t's counts).
- Expand r: if map[ch] > 0 the char is useful -> count++. Always decrement map[ch]
  (chars not in t or extra copies go negative = surplus).
- count == t.length() -> window has every char of t (with duplicates). Record the
  smallest window (sind, minlen), then shrink from l: add s[l] back; if it becomes
  > 0, the window just lost a needed char -> count--.
- Chars not in t never go above 0, so they never decrement count.
- sind == -1 -> no valid window -> "".
- Time: O(m + n), Space: O(k) distinct chars (could use int[128] instead of HashMap).
*/
class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int count = 0;
        int minlen = Integer.MAX_VALUE;
        int l = 0;
        int sind = -1;

        for (int r = 0; r < s.length(); r++) {
            char temp = s.charAt(r);
             if (map.containsKey(temp) && map.get(temp) > 0) {
                    count++;
                }
                map.put(temp, map.getOrDefault(temp,0) - 1);
         
            while (count == t.length()) {
                if (r - l + 1 < minlen) {
                    minlen = r - l + 1;
                    sind = l;
                }
                char temp2 = s.charAt(l);
                    map.put(temp2, map.get(temp2) + 1);
                    if (map.get(temp2) > 0) {
                        count--;
                }
                l++;
            }
        }
        return sind == -1 ? "" : s.substring(sind, sind + minlen);
    }
}




//slightly different approach
/*
NOTES & INTUITION (same window, count = chars still missing):
- count starts at t.length() and counts DOWN: each useful char (map[ch] > 0)
  decrements it; count == 0 means the window covers all of t.
- Shrinking: put s[l] back; if map[s[l]] > 0 we lost a needed char -> count++.
- Mirror image of the version above (count up to t.length vs down to 0).
- The System.out.println(map) is just debug output (slows it on LeetCode).
- Time: O(m + n), Space: O(k) distinct chars.
*/



// class Solution {
//     public String minWindow(String s, String t) {
//         int count=0;
//         HashMap<Character, Integer> map = new HashMap<>();
//         int l=0;
//         int minlen=Integer.MAX_VALUE;
//         int sidx=-1;
//         for(char ch : t.toCharArray()){
//             map.put(ch,map.getOrDefault(ch,0)+1);
//             count++;
//         }

//         for(int r =0; r<s.length(); r++){
//             char temp= s.charAt(r); 
//             if(map.containsKey(temp) && map.get(temp)>0){
//                 count--;
//             }
//             map.put(temp,map.getOrDefault(temp,0)-1);

//             while(count==0){
//                 if(r-l+1<minlen){
//                     minlen= r-l+1;
//                     sidx=l;
//                 }
//                 char temp2= s.charAt(l);
//                 map.put(temp2,map.get(temp2)+1);
//                 if(map.get(temp2)>0) count++;
//                 l++;
//             }
//         }
//         System.out.println(map);
//         return sidx==-1?"":s.substring(sidx,sidx+minlen);

//     }
// }













