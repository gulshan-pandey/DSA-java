package DSA.hashing;

import java.util.Arrays;
import java.util.HashMap;

public class IsomorphicStrings {
    /**
     * Given two strings s and t, determine if they are isomorphic.

        Two strings s and t are isomorphic if the characters in s can be replaced to get t.

        All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

        

        Example 1:

        Input: s = "egg", t = "add"

        Output: true

        Explanation:

        The strings s and t can be made identical by:

        Mapping 'e' to 'a'.
        Mapping 'g' to 'd'.
        Example 2:

        Input: s = "foo", t = "bar"

        Output: false

        Explanation:

        The strings s and t can not be made identical as 'o' needs to be mapped to both 'a' and 'r'.

        Example 3:

        Input: s = "paper", t = "title"

        Output: true
     */
}



/*
NOTES & INTUITION (Two HashMaps, s->t and t->s):
- Isomorphic = one-to-one mapping (bijection). One map alone only checks
  s->t consistency; "ab" -> "aa" would pass, so also keep map2 for t->s.
- For each position: if mapping exists it must match, else create it. Mismatch -> false.
- .equals() used to compare Character objects (safe, avoids == on boxed values).
- Time: O(n), Space: O(k) distinct chars.
*/
// class Solution {
//     public boolean isIsomorphic(String s, String t) {
//         HashMap<Character, Character> map = new HashMap<>();
//         HashMap<Character, Character> map2 = new HashMap<>();

//         for(int i =0; i<s.length(); i++){
//             char c1 = s.charAt(i);
//             char c2 = t.charAt(i);
//             if(map.containsKey(c1)){
//                 if(!map.get(c1).equals(c2)) return false;
//             }else{
//                 map.put(c1,c2);
//             }


//              if(map2.containsKey(c2)){
//                 if(!map2.get(c2).equals(c1)) return false;
//             }else{
//                 map2.put(c2,c1);
//             }

//         }
//         return true;

//     }
// }





// optimized approach


/*
NOTES & INTUITION (One HashMap + values().contains):
- Fail if c1 already maps to something else, OR c1 is new but c2 is already
  used as a value by another char (enforces one-to-one with a single map).
- map.get(c1)!=c2 compares Character with char -> auto-unboxing, so it's a value compare.
- Caveat: map.values().contains(c2) is a linear scan, so this is not really faster
  than two maps: O(n * k) worst case (k <= 256, so fine in practice).
- Space: O(k).
*/
// class Solution {
//     public boolean isIsomorphic(String s, String t) {
//         HashMap<Character, Character> map = new HashMap<>();

//         for(int i =0; i<s.length(); i++){
//             char c1 = s.charAt(i);
//             char c2 = t.charAt(i);
//             if((map.containsKey(c1) && map.get(c1)!=c2) ||
//                 (!map.containsKey(c1)&& map.values().contains(c2))){
//                  return false;
//             }else{
//                 map.put(c1,c2);
//             }

//         }
//         return true;

//     }
// }












/*
NOTES & INTUITION (Two int[256] arrays as maps):
- c1[s char] = mapped t char, c2[t char] = mapped s char; -1 = not mapped yet.
- Both unmapped -> create the pair. Mappings are only ever set together, so
  c1[st]==ts iff c2[ts]==st; any mismatch makes both != true -> return false.
- Arrays instead of HashMap -> no boxing, O(1) direct index by char code.
- Assumes chars are ASCII (< 256), which LeetCode guarantees.
- Time: O(n), Space: O(1) (fixed 256-size arrays).
*/
class Solution {
    public boolean isIsomorphic(String s, String t) {

        int [] c1 = new int[256];
        int [] c2 = new int[256];

        Arrays.fill(c1,-1);
        Arrays.fill(c2,-1);
        for(int i=0; i<s.length();i++){
            char st  =s.charAt(i);
            char ts  =t.charAt(i);


            if(c1[st] ==-1 && c2[ts]==-1){
                 c1[st]=ts;
                c2[ts]=st;
            }else if(c1[st]!=ts && c2[ts]!=st){
                return false;
            }

            // if((c1[st]!=-1 && c1[st]!=(int)ts)) return false;
            // else if((c2[ts]!=-1 && c2[ts]!=(int)st)) return false;
            // else{

            //     c1[st]=ts;
            //     c2[ts]=st;
            // }


        }

    return true;
    }
}

