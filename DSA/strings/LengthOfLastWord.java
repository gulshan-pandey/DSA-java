package DSA.strings;
public class LengthOfLastWord {
 
}



//optimal approaches!

/*
NOTES & INTUITION (Reverse scan, count then stop at space):
- Problem (LC 58): return the length of the last word in s (words separated by spaces,
  possibly trailing spaces).
- Scan from the end: count non-space chars; once count > 0 and we hit a space,
  the last word is finished -> return count.
- Trailing spaces are skipped automatically since count is still 0 there.
- Time: O(n) worst (O(len of trailing part) typical), Space: O(1).
*/
// class Solution {
//     public int lengthOfLastWord(String s) {
//         int count =0;
//     for(int i=s.length()-1; i>=0;i--){
//         if(s.charAt(i)!=' '){
//             count++;
//         }
//         if(count>0 && s.charAt(i)==' '){
//             return count;
//         }

//     }
//         return count;
//     }
// }



/*
NOTES & INTUITION (split by space):
- s.split(" ") gives words (plus empty strings for repeated spaces); take the last.
- Works with trailing spaces because split drops TRAILING empty strings.
- Caveat: splits the whole string -> O(n) time and O(n) extra space; slower than
  scanning from the end. Regex split(" +") / trim() would be more robust.
*/
//class Solution {
//    public int lengthOfLastWord(String s) {
//        String[] arr = s.split(" ");
//        String value =arr[arr.length- 1];
//        return value.length();
//    }
//}




/*
NOTES & INTUITION (Reverse scan with continue/break):
- Same as the first approach, written with explicit cases:
  count == 0 && space -> still in trailing spaces -> continue;
  count != 0 && space -> word ended -> break; else count++.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int lengthOfLastWord(String s) {
//         int count =0; 
//         for(int i =s.length()-1; i>=0; i--){
//             if(count==0&& s.charAt(i)==' ') continue;
//             else if(count!=0 && s.charAt(i)==' ') break;
//             else count++;

            
//         }
//         return count;
//     }
// }



/*
NOTES & INTUITION (trim + reverse count):
- trim() removes leading/trailing spaces, so the string now ends with the last word.
- Count chars from the end until the first space (or start of string).
- trim() creates a new string -> O(n) extra space; otherwise simple.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     public int lengthOfLastWord(String s) {
//         s=s.trim();
//         int count=0;
//         for(int i=s.length()-1; i>=0; i--){
//             if(s.charAt(i) == ' '){
//                 return count;
//             }
//             else{
//                 count++;
//             }
//         }
//         return count;
//     }
// }