package DSA.twopointers;

public class ReverseString {
    
}





/*
NOTES & INTUITION (two pointers + XOR swap):
- Reverse = swap s[i] with its mirror s[n-1-i] for the first n/2 positions.
- XOR swap (a^=b; b^=a; a^=b) swaps without a temp variable, since a^b^b = a.
- Gotcha: XOR swap zeroes the value if i == j; safe here because i < n/2.
- Odd length: the middle char is never touched (it stays in place).
- Time: O(n), Space: O(1) in-place.
*/
class Solution {
    public void reverseString(char[] s) {
        for (int i = 0; i < s.length / 2; i++) {
            int j = s.length - 1 - i;
                s[i] ^= s[j];
                s[j] ^= s[i];
                s[i] ^= s[j];
            
        }
    }
}



// using temp variable

/*
NOTES & INTUITION (two pointers f/l + temp swap):
- f from the front, l from the back; swap while f < l, move both inward.
- Caveat: the loop runs all n iterations even though swaps stop after n/2
  (the `if (f < l)` just skips the rest) - `while (f < l)` would be cleaner.
- Time: O(n), Space: O(1).
*/


// class Solution {
//     public void reverseString(char[] s) {
//         int f=0;
//         int l=s.length-1;
//         for(int i=0;i<s.length;i++){
//             if(f<l){
//                 char temp=s[f];
//                 s[f]=s[l];
//                 s[l]=temp;
//             }
//             f++;
//             l--;
//         }
//     }
// }
