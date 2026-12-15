package DSA.strings;
public class StringReverse {
    

   
}





/*
NOTES & INTUITION (Reverse words: trim + split on \\s+ + build backwards):
- trim() removes leading/trailing spaces; split("\\s+") splits on one OR
  MORE whitespace, so extra spaces between words disappear.
- Loop words from last to first, adding " " except after the last word (i==0).
- Caveat: `rev +=` in a loop creates a new String each time -> O(n^2) worst
  case; StringBuilder (approach below) is the better version.
- Class name is lowercase `solution` (works, but LeetCode expects Solution).
- Time: O(n^2) worst due to concat, Space: O(n).
*/
class solution{
    String reverseWords(String s) {
        String[] words= s.trim().split("\\s+");         // \\s+ means space
        String rev="";
        for(int i=words.length-1;i>=0;i--){
            if(i==0){
                rev+=words[i];
            }
           else rev+=words[i]+" ";
       } 
       return rev;
    }
}    




/*
NOTES & INTUITION (Reverse a string with recursion - characters, not words):
- reverse(s) = reverse(s without first char) + first char.
- Base case: empty string -> "".
- Each substring() + concat copies the string -> O(n^2) time, and recursion
  depth n -> O(n) stack (StackOverflow for very long strings).
- Iterative alternative: new StringBuilder(s).reverse().toString() -> O(n).
*/
//recursion method

// public static String reverseString(String str) {
//     if (str.isEmpty()) {
//         return "";
//     }
//     return reverseString(str.substring(1)) + str.charAt(0);
// }

// public static void main(String[] args) {
//     String strr= "Hello world";

//     System.out.println(reverseString(strr));
// }








/*
NOTES & INTUITION (Reverse words with StringBuilder):
- Same trim + split("\\s+") idea; append words from the end.
- Add " " only when i > 0 so there's no trailing space.
- StringBuilder append is amortized O(1) -> avoids O(n^2) String concat.
- Time: O(n), Space: O(n).
*/
//optimal approach using string builder
// class Solution {
    //     public String reverseWords(String s) {
        //         String[] words = s.trim().split("\\s+");
//         StringBuilder rev = new StringBuilder();
        
//         for (int i = words.length - 1; i >= 0; i--) {
//             rev.append(words[i]);
//             if (i > 0) {
//                 rev.append(" ");
//             }
//         }
        
//         return rev.toString();
//     }
// }


