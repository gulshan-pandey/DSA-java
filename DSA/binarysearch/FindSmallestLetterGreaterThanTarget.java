package DSA.binarysearch;
public class FindSmallestLetterGreaterThanTarget {
    /**
     * You are given an array of characters letters that is sorted in non-decreasing order, and a character target. There are at least two different characters in letters.

        Return the smallest character in letters that is lexicographically greater than target. If such a character does not exist, return the first character in letters.

        

        Example 1:

        Input: letters = ["c","f","j"], target = "a"
        Output: "c"
        Explanation: The smallest character that is lexicographically greater than 'a' in letters is 'c'.
        
        Example 2:

        Input: letters = ["c","f","j"], target = "c"
        Output: "f"
        Explanation: The smallest character that is lexicographically greater than 'c' in letters is 'f'.
       
        Example 3:

        Input: letters = ["x","x","y","y"], target = "z"
        Output: "x"
        Explanation: There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
     * 
     */
}



/*
NOTES & INTUITION (binary search for upper bound / ceiling strictly greater):
- If target < letters[mid], mid is a candidate -> search left (high = mid-1);
  else (letters[mid] <= target) the answer must be to the right (low = mid+1).
- Equal goes RIGHT because we need strictly greater, so duplicates are skipped.
- After the loop `low` = first index with letters[low] > target.
- If no such letter, low == letters.length -> `low % letters.length` wraps to index 0.
- Time: O(log n), Space: O(1).
*/
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high =letters.length-1;

        while(low<=high){
            int mid = low + ( high-low)/2;
            if(target<letters[mid]){
                high = mid-1;
            }else{
                low = mid+1;
            }

        }
        // return low == letters.length? letters[0] :letters[low];
        
        return letters[low % letters.length];
    }
}