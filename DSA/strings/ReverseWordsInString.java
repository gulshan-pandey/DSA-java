package DSA.strings;

public class ReverseWordsInString {
    /*
     
Input: s = "the sky is blue"
Output: "blue is sky the"



Example 2:
Input: s = "  hello world  "
Output: "world hello"


Example 3:
Input: s = "a good   example"
Output: "example good a"



*/
    
}






/*
NOTES & INTUITION (trim + split on \\s+ + build backwards):
- trim() removes leading/trailing spaces so split doesn't give an empty
  first word; "\\s+" (regex: one or more whitespace) collapses multiple spaces.
- Append words from last to first, adding " " only between words (i > 0).
- Time: O(n), Space: O(n).
*/
class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder rev = new StringBuilder();
        
        for (int i = words.length - 1; i >= 0; i--) {
            rev.append(words[i]);
            if (i > 0) {
                rev.append(" ");
            }
        }
        
        return rev.toString();
    }
}



// with regix
/*
NOTES & INTUITION (split on single space, skip empties):
- split(" ") on "a good   example" gives empty strings between the extra
  spaces -> `if (arr[i].length() == 0) continue;` skips them.
- Every word gets a trailing " ", so the final trim() removes the last one.
- Note: this and the class above are BOTH active `class Solution` in the same
  file -> duplicate class compile error; keep only one uncommented.
- Time: O(n), Space: O(n).
*/

 class Solution {
        public String reverseWords(String s) {
            String[] arr = s.trim().split(" ");
           
             var sb = new StringBuilder();
            for(int i=arr.length-1; i>=0; i--){
                if(arr[i].length()==0) continue;
                sb.append(arr[i]).append(" ");
            }

            return sb.toString().trim();


        }
  }
     


