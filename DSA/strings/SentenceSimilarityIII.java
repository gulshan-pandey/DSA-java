package DSA.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SentenceSimilarityIII {
    
    /**
     * You are given two strings sentence1 and sentence2, each representing a sentence composed of words. A sentence is a list of words that are separated by a single space with no leading or trailing spaces. Each word consists of only uppercase and lowercase English characters.

        Two sentences s1 and s2 are considered similar if it is possible to insert an arbitrary sentence (possibly empty) inside one of these sentences such that the two sentences become equal. Note that the inserted sentence must be separated from existing words by spaces.

        For example,

        s1 = "Hello Jane" and s2 = "Hello my name is Jane" can be made equal by inserting "my name is" between "Hello" and "Jane" in s1.
        s1 = "Frog cool" and s2 = "Frogs are cool" are not similar, since although there is a sentence "s are" inserted into s1, it is not separated from "Frog" by a space.
        Given two sentences sentence1 and sentence2, return true if sentence1 and sentence2 are similar. Otherwise, return false.

        

        Example 1:

        Input: sentence1 = "My name is Haley", sentence2 = "My Haley"

        Output: true

        Explanation:

        sentence2 can be turned to sentence1 by inserting "name is" between "My" and "Haley".

        Example 2:

        Input: sentence1 = "of", sentence2 = "A lot of words"

        Output: false

        Explanation:

        No single sentence can be inserted inside one of the sentences to make it equal to the other.

        Example 3:

        Input: sentence1 = "Eating right now", sentence2 = "Eating"

        Output: true

        Explanation:

        sentence2 can be turned to sentence1 by inserting "right now" at the end of the sentence.
     */
}


/*
NOTES & INTUITION (Match common prefix + common suffix of words):
- Inserting a sentence in the middle means: shorter sentence = prefix + suffix
  of the longer one (word-wise). So eat matching words from the front, then
  from the back; similar iff all words of the shorter one got consumed.
- Swap so s1 is the longer (by char length) and s2 the shorter.
- Suffix loop uses `l >= k` so a word already matched as prefix isn't reused.
- Return l < k -> every word of s2 matched by prefix or suffix.
- Split on " " so "Frog" != "Frogs" (word-level compare, not char-level).
- Time: O(n + m) words/chars, Space: O(n + m) for the split arrays.
*/
class Solution {
    public boolean areSentencesSimilar(String s1, String s2) {
        if (s1.length() < s2.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }

        List<String> vec1 = new ArrayList<>();              // can also be done using Arrays
        List<String> vec2 = new ArrayList<>();

        // Splitting strings by spaces
        vec1 = Arrays.asList(s1.split(" "));
        vec2 = Arrays.asList(s2.split(" "));

        int i = 0, j = vec1.size() - 1; // s1 (vec1)
        int k = 0, l = vec2.size() - 1; // s2 (vec2)

        // Check for matching prefix
        while (k < vec2.size() && i < vec1.size() && vec2.get(k).equals(vec1.get(i))) {
            k++;
            i++;
        }

        // Check for matching suffix
        while (l >= k && vec2.get(l).equals(vec1.get(j))) {
            j--;
            l--;
        }

        return l < k;
    }
}




/*
NOTES & INTUITION (Prefix count + suffix count, l + r >= len):
- Count matching words from the front (l) and from the back (r) independently.
- If l + r >= s2.length, s2 is fully covered by a prefix + suffix of s1.
- Caveat: no swap here - if s2 has more words it returns false, so a case
  where sentence1 is the shorter one (e.g. "Eating" vs "Eating right now")
  gives a wrong answer. Fix would be to swap so s2 is always the shorter.
- Time: O(n + m), Space: O(n + m) for split arrays.
*/
// class Solution {
//     public boolean areSentencesSimilar(String sentence1, String sentence2) {
   
//         String[] s1=sentence1.split(" ");
//         String[] s2=sentence2.split(" ");
//         if (s2.length > s1.length) {
//             return false;
//         }
        
//         int l = 0;
//         int r = 0;
        
//         // Check for matching prefix
//         while (l < s2.length && s2[l].equals(s1[l])) {
//             l++;
//         }
        
//         // Check for matching suffix
//         while (r < s2.length && s2[s2.length - 1 - r].equals(s1[s1.length - 1 - r])) {
//             r++;
//         }
        
//         // If the sum of matching prefix and suffix covers the entire sentence2, return true
//         return l + r >= s2.length;
//     }
// }