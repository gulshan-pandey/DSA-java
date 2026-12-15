package DSA.maths;

public class StrictlyPalindromicNumber {
    /*
     * An integer n is strictly palindromic if, for every base b between 2 and n - 2 (inclusive), the string representation of the integer n in base b is palindromic.

        Given an integer n, return true if n is strictly palindromic and false otherwise.

        A string is palindromic if it reads the same forward and backward.

        

        Example 1:

        Input: n = 9
        Output: false
        Explanation: In base 2: 9 = 1001 (base 2), which is palindromic.
        In base 3: 9 = 100 (base 3), which is not palindromic.
        Therefore, 9 is not strictly palindromic so we return false.
        Note that in bases 4, 5, 6, and 7, n = 9 is also not palindromic.
        Example 2:

        Input: n = 4
        Output: false
        Explanation: We only consider base 2: 4 = 100 (base 2), which is not palindromic.
        Therefore, we return false.
     * 
     */
}






/*
NOTES & INTUITION (Simulate: convert to every base, check palindrome):
- For each base b in [2, n-2]: build digits with n % b, n /= b, reverse,
  then two-pointer palindrome check. Any failure -> false.
- convert() appends digits as numbers, so a digit >= 10 becomes 2 chars;
  could break the palindrome check for big bases, but it never matters here
  because of the trick below.
- Math trick: in base n-2, n = "12" for every n >= 5 (and n = 4 is "100" in
  base 2), so the answer is ALWAYS false -> `return false;` is O(1).
- Time (simulation): O(n * log n), Space: O(log n) per conversion.
*/
class Solution {
    public boolean isStrictlyPalindromic(int n) {
        for (int b = 2; b <= n - 2; b++) {
            String s = convert(n, b);
            if (!isPalindrome(s)) {
                return false;
            }
        }
        return true;
    }

    // Method to convert a number 'n' to base 'b'
    private String convert(int n, int b) {
        StringBuilder s = new StringBuilder();
        while (n > 0) {
            s.append(n % b);
            n /= b;
        }
        return s.reverse().toString();
    }

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
