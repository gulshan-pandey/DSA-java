package DSA.strings;

public class StringCompression {
    /*
     * Input: chars = ["a","a","b","b","c","c","c"]
     * Output: Return 6, and the first 6 characters of the input array should be: ["a","2","b","2","c","3"]
     * 
     * 
     * Input: chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
     * Output: Return 4, and the first 4 characters of the input array should be: ["a","b","1","2"]
     * 
     * 
     * 
     */

}






/*
NOTES & INTUITION (Count runs, write char + count digits):
- Walk groups of equal consecutive chars; when a run ends, write the char
  and, only if count > 1, each digit of the count ("12" -> '1','2').
- i goes up to chars.length so the last run is flushed in the else-branch
  (the `i < chars.length &&` guard prevents out of bounds).
- Uses an extra arr[] then copies back; problem asks for O(1) extra space ->
  can write directly into chars with a write pointer j (j never passes i).
- Time: O(n), Space: O(n) here (O(1) with the in-place write pointer).
*/
// class Solution {
//     public int compress(char[] chars) {
//         if (chars.length == 0)
//             return 0;
//         if (chars.length == 1)
//             return 1;

//         int j = 0;
//         int count = 1;
//         char[] arr = new char[chars.length];
//         for (int i = 1; i <= chars.length; i++) {      // i <= chars.length because (i-1) index is used everywhere

//             if (i<chars.length && chars[i] == chars[i - 1]) {
//                 count++;
//             } else {
//                 arr[j++] = chars[i - 1];

//                 if (count > 1) {
//                     String temp = Integer.toString(count);
//                     for (char elem : temp.toCharArray()) {
//                         arr[j++] = elem;

//                     }
//                 }
//                 count = 1;

//             }

//         }

//         for (int i = 0; i < j; i++) {           // Copy the result back to chars
//             chars[i] = arr[i];

//         }

//         return j;           // Return the new length
//     }
// }
