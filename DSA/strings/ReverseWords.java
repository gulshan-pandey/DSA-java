package DSA.strings;
public class ReverseWords {
    
    /**
     * Given a String str, reverse the string without reversing its individual words. Words are separated by dots.

        Note: The last character has not been '.'. 

        Examples :

        Input: str = i.like.this.program.very.much
        Output: much.very.program.this.like.i
        Explanation: After reversing the whole string(not individual words), the input string becomes much.very.program.this.like.i
        Input: str = pqr.mno
        Output: mno.pqr
        Explanation: After reversing the whole string , the input string becomes mno.pqr
     */
}



/*
NOTES & INTUITION (split + two-pointer swap of words):
- split("\\.") -> '.' is a regex meta-char (any char), so it must be escaped.
- Reverse the array of words with i/j swapping (words themselves untouched).
- String.join(".", temp) glues them back with dots.
- Time: O(n), Space: O(n) for the words array.
*/
// class Solution {
//     String reverseWords(String str) {
//         // code here
//         String[] temp = str.split("\\.");
//         int i=0;
//         int j=temp.length-1;
//         while(j>i){
//             String t =temp[i];
//             temp[i]=temp[j];
//             temp[j]=t;
//             i++;
//             j--;
//         }
//         return String.join(".",temp);
//     }
// }



/*
NOTES & INTUITION (Collections.reverse):
- Same split on "\\.", but wrap in an ArrayList and let Collections.reverse
  do the swapping, then String.join(".").
- new ArrayList<>(Arrays.asList(..)) - Arrays.asList alone is also reversible
  (it's fixed-size but supports set), so the copy is optional.
- Needs imports: java.util.* (List, ArrayList, Arrays, Collections).
- Time: O(n), Space: O(n).
*/
// class Solution {
    //     String reverseWords(String str) {
        //         List<String> words = new ArrayList<>(Arrays.asList(str.split("\\.")));
//         Collections.reverse(words);
//         return String.join(".", words);
//     }
// }



/*
NOTES & INTUITION (Stack - LIFO reverses order):
- Push every word, then pop -> words come out last-to-first.
- Append "." only if the stack is still non-empty -> no trailing dot.
- Time: O(n), Space: O(n) (stack + builder).
*/
// class Solution {
//         String reverseWords(String str) {
//                 String[] words = str.split("\\.");
//                 Stack<String> stack = new Stack<>();
        
//                 for (String word : words) {
//             stack.push(word);
//         }
        
//         StringBuilder reversed = new StringBuilder();
//         while (!stack.isEmpty()) {
//             reversed.append(stack.pop());
//             if (!stack.isEmpty()) {
//                 reversed.append(".");
//             }
//         }

//         return reversed.toString();
//     }
// }







/*
NOTES & INTUITION (recursion on the last dot):
- Answer = last word + "." + reverseWords(everything before the last dot).
- Base case: no dot left (lastIndexOf == -1) -> single word, return it.
- Caveat: substring + concatenation each level copies the string ->
  O(n^2) time worst case, and O(w) recursion depth (w = number of words).
*/
// class Solution {
    //     String reverseWords(String str) {
        //         int dotIndex = str.lastIndexOf('.');
        //         if (dotIndex == -1) {
            //             return str;
            //         }
        
//         return str.substring(dotIndex + 1) + "." + reverseWords(str.substring(0, dotIndex));
//     }
// }







/*
NOTES & INTUITION (Streams + collectingAndThen):
- Stream the split words, collect to a List, then the "finisher" lambda
  reverses it and joins with ".".
- Same logic as the Collections.reverse version, just written functionally.
- Needs imports: java.util.*, java.util.stream.Collectors.
- Time: O(n), Space: O(n).
*/
// class Solution {
//     String reverseWords(String str) {
//         return Arrays.stream(str.split("\\."))
//                     .collect(Collectors.collectingAndThen(
//                         Collectors.toList(),
//                         list -> {
//                             Collections.reverse(list);
//                             return String.join(".", list);
//                         }
//                     ));
//     }
// }