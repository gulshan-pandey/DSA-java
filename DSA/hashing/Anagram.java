package DSA.hashing;
public class Anagram {
    

    /*
    Given two strings s and t, return true if t is an anagram of s, and false otherwise.
            
            Example 1:
            
            Input: s = "anagram", t = "nagaram"
            
            Output: true


            
            Example 2:
            
            Input: s = "rat", t = "car"
            
            Output: false
     */
}



/*
NOTES & INTUITION (frequency array of 26):
- Anagram = same characters with same counts. Different lengths -> false immediately.
- Count up for every char of s, count down for every char of t.
- Since lengths are equal, if any count goes below 0 then t has an extra char
  -> some other char must be missing -> return false early.
- `ch - 'a'` assumes only lowercase English letters (use a HashMap for unicode).
- Time: O(n), Space: O(1) (fixed 26-size array).
*/
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()) return false;

        int[] arr=  new int[26];
        for(char ch : s.toCharArray()){
            arr[ch-'a']++;
        }
        for(char ch : t.toCharArray()){
            arr[ch-'a']--;
            if(arr[ch-'a']<0) return false;
        }
        return true;

    }
}


//shortcut

/*
NOTES & INTUITION (sort both and compare):
- Two strings are anagrams iff their sorted character arrays are equal.
- Length check first is a cheap early exit.
- Arrays.equals compares element by element (== on the arrays would compare references).
- Needs `import java.util.Arrays;` if uncommented.
- Time: O(n log n), Space: O(n) for the char arrays.
*/
// class Solution {
//     // Function is to check whether two strings are anagram of each other or not.
//     public static boolean isAnagram(String a, String b) {
//         // If lengths of the strings are not equal, they cannot be anagrams
//         if (a.length() != b.length()) {
//             return false;
//         }
        
//         // Convert strings to char arrays and sort them
//         char[] charArrayA = a.toCharArray();
//         char[] charArrayB = b.toCharArray();
//         Arrays.sort(charArrayA);
//         Arrays.sort(charArrayB);
        
//         // Compare the sorted char arrays
//         return Arrays.equals(charArrayA, charArrayB);
//     }
// }
