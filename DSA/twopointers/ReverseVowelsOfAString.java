package DSA.twopointers;

public class ReverseVowelsOfAString {
    /*
     * 
     * Given a string s, reverse only all the vowels in the string and return it.

        The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.

        

        Example 1:

        Input: s = "IceCreAm"

        Output: "AceCreIm"

        Explanation:

        The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes "AceCreIm".



        Example 2:

        Input: s = "leetcode"

        Output: "leotcede"

        
     * 
     */
}



/*
NOTES & INTUITION (two pointers skipping non-vowels):
- Like reversing a string, but only vowel positions take part.
- i moves right until a vowel, j moves left until a vowel, then swap and step
  both inward. `i < j` inside the inner whiles stops them crossing.
- If they meet (i == j) the swap is with itself -> harmless.
- isVovel uses "aeiouAEIOU".indexOf(ch) -> handles both cases.
- Strings are immutable -> work on a char[] and build a new String.
- Time: O(n), Space: O(n) for the char array.
*/
class Solution {
    public String reverseVowels(String s) {
        var arr = s.toCharArray();
        int i =0;
        int j  = s.length()-1;

        while(i<j ){
           

            while(!isVovel(arr[i])   && i<j ) i++;
            while(!isVovel(arr[j])  && i<j ) j--;
            
            char temp = arr[i];
            arr[i]= arr[j];
            arr[j]= temp;
            i++;
            j--;

        }
        return new String(arr);
    }

    boolean isVovel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
