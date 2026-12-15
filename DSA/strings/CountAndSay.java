package DSA.strings;

import java.util.Arrays;

public class CountAndSay {
    
    /*
     * Input: n = 4
     * Output: "1211"
     * Explanation:

        countAndSay(1) = "1"
        countAndSay(2) = RLE of "1" = "11"
        countAndSay(3) = RLE of "11" = "21"
        countAndSay(4) = RLE of "21" = "1211"


     *Input: n = 1
     * Output: "1"
     * 
     */


     public static void main(String[] args) {
        char[] arr = new char[5];
        System.out.println(Arrays.toString(arr));
     }
}





/*
NOTES & INTUITION (Recursion + run-length encoding):
- countAndSay(n) = RLE of countAndSay(n-1); base case n == 1 -> "1".
- Scan with i from 1 to say.length() INCLUSIVE: when i hits the end or the
  char changes, flush "count + char(i-1)" and reset count = 1.
- The `i < say.length()` guard inside the if lets the last run be flushed
  inside the loop (no extra append after the loop).
- Time: O(sum of lengths of all terms) (length grows ~1.3x per step),
  Space: O(n) recursion depth + O(len) for the StringBuilder.
*/
//class Solution {
//    public String countAndSay(int n) {
//        if(n==1){
//            return "1";
//        }
//        StringBuilder sb = new StringBuilder();
//        String say = countAndSay(n-1);
//
//        int count=1;
//        for(int i =1; i<=say.length();i++){
//            if(i<say.length() && say.charAt(i)==say.charAt(i-1)){
//                count++;
//            }else{
//                sb.append(count).append(say.charAt(i-1));
//
//                count=1;
//            }
//
//        }
//        return sb.toString();
//    }
//}







//another way
/*
NOTES & INTUITION (Recursion + RLE, flush after loop):
- Same idea, but loop runs i < say.length(), so the final run is never
  flushed inside the loop -> extra sb.append(count).append(lastChar) after it.
- Forgetting that final append is the classic bug in this problem.
- Could also be done iteratively (loop from 1 to n) to avoid recursion.
- Time: O(sum of term lengths), Space: O(n) recursion + O(len) builder.
*/


// class Solution {
//     public String countAndSay(int n) {
//         if (n == 1) {
//             return "1";
//         }
//         StringBuilder sb = new StringBuilder();
//         String say = countAndSay(n - 1);
        
//         int count = 1;
//         for (int i = 1; i < say.length(); i++) {
//             if (say.charAt(i) == say.charAt(i - 1)) {
//                 count++;
//             } else {
//                 sb.append(count).append(say.charAt(i - 1));
//                 count = 1; 
//             }
//         }
//         sb.append(count).append(say.charAt(say.length() - 1));
        
//         return sb.toString();
//     }
// }
