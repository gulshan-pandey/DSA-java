package DSA.hashing;
public class RansomNote {
    /**
     * Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

        Each letter in magazine can only be used once in ransomNote.

        

        Example 1:

        Input: ransomNote = "a", magazine = "b"
        Output: false

        Example 2:

        Input: ransomNote = "aa", magazine = "ab"
        Output: false

        Example 3:

        Input: ransomNote = "aa", magazine = "aab"
        Output: true

     */
}





/*
NOTES & INTUITION (HashMap frequency count):
- Count every char of magazine (the "supply"), then spend one per char of ransomNote.
- If a needed char is missing from the map -> can't build -> false.
- Removing the key when its count hits 0 makes the next lookup of that char fail
  (containsKey false), which is how "used up" is detected.
- Time: O(m + r), Space: O(k) distinct chars (<= 26 for lowercase).
*/
// class Solution {         // hashmap approach
//     public boolean canConstruct(String ransomNote, String magazine) {
//         var map = new HashMap<Character,Integer>();
//         for(char ch : magazine.toCharArray()){
//             map.put(ch,map.getOrDefault(ch,0)+1);
//         }
//         for(char ch : ransomNote.toCharArray()){
//             if(map.containsKey(ch)){
//                 map.put(ch,map.get(ch)-1);
//                 if(map.get(ch)==0){
//                     map.remove(ch);
//                 }
//             } else return false;
//         }
//         return true;
//     }
// }




//optimized  :   by using fixed size array for storing characters of magazine
/*
NOTES & INTUITION (int[26] frequency array):
- Same idea as the HashMap, but only lowercase letters -> index with ch - 'a'.
- ++ for each magazine letter, -- for each ransomNote letter; the moment any
  count goes below 0 the note needs more of that letter than exists -> false.
- Faster than HashMap: no boxing/hashing, fixed 26 slots.
- Quick extra check possible: if r.length() > m.length() -> false.
- Time: O(m + r), Space: O(1) (26 ints).
*/

class Solution {
    public boolean canConstruct(String r, String m) {
        int letters[] = new int[26];

        
        char arr1[] = m.toCharArray();
        char arr2[] = r.toCharArray();
        for(char ch: arr1){
            letters[ch -'a']++;
        }

        for(char ch: arr2){

            letters[ch -'a']--;
            if(letters[ch-'a']<0) return false;
        }
        return true;
    }
}


