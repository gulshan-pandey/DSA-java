package DSA.twopointers;

/*
NOTES & INTUITION (XOR basics):
- x ^ x = 0 and x ^ 0 = x, XOR is commutative/associative -> a^b^b = a.
- That's why 3 XORs can swap two values without a temp variable.
*/
public class ReverseArrayOfChar {

    // a^b=c  => a^c=b  => b^c=a             basic principal of xor
}


//brute force
/*
NOTES & INTUITION (two pointers + temp swap):
- left starts at 0, right at end; swap s[left], s[right] and move inward
  until they meet -> each pair swapped once.
- Odd length: middle char stays put (loop stops when right == left).
- Note: `System.out.println(s)` is missing a ';' (won't compile if uncommented),
  and printing isn't needed - LeetCode checks the array in-place.
- Time: O(n), Space: O(1).
*/

// class Solution {
//     public void reverseString(char[] s) {
//       int left =0;
//       int right = s.length -1;
//       while(right>left){
//         char temp = s[left];
//         s[left]= s[right];
//         s[right] = temp;

//         left++;
//         right--;

//       }
//       System.out.println(s)
//     }
// }





//optimized
/*
NOTES & INTUITION (XOR swap):
- Same two-pointer reversal, i from front and j = n-1-i from back, n/2 swaps.
- s[i]^=s[j]; s[j]^=s[i]; s[i]^=s[j]; swaps without a temp variable.
- Gotcha: XOR swap breaks if i == j (value becomes 0); safe here because
  i < n/2 means i never equals j.
- Not actually faster than a temp swap - just no extra variable.
- Time: O(n), Space: O(1).
*/

// class Solution {
//     public void reverseString(char[] s) {
//         for (int i = 0; i < s.length / 2; i++) {
//             int j = s.length - 1 - i;
//             s[i] ^= s[j];
//             s[j] ^= s[i];
//             s[i] ^= s[j];
//         }
//     }
// }


