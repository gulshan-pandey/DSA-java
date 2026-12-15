package DSA.maths;
public class ThreeConsecutiveOdds {
    /*
     * Given an integer array arr, return true if there are three consecutive odd numbers in the array. Otherwise, return false.
 
     * Input: arr = [2,6,4,1]
        Output: false
        Explanation: There are no three consecutive odds.
     * 
     * 
     * Input: arr = [1,2,34,3,4,5,7,23,12]
        Output: true
        Explanation: [5,7,23] are three consecutive odds.
     */
}







/*
NOTES & INTUITION (Counter of current odd streak):
- x counts consecutive odds; odd -> x++ (return true as soon as x == 3),
  even -> reset x = 0.
- GOTCHA: arr[i] % 2 == 1 fails for negative odds (-3 % 2 == -1); fine here
  since constraints are positive. `% 2 != 0` is the safe check.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public boolean threeConsecutiveOdds(int[] arr) {
//         int x =0;
//         for(int i=0;i<arr.length;i++){
//            if(arr[i]%2==1){
//             x++;
//             if(x==3){
//                 return true;
//             }
//            }else x=0;
//         }
//         return false;
//     }
// }




// using java 8

/*
NOTES & INTUITION (Java 8 IntStream window of 3):
- IntStream.range(0, n-2) gives every start index of a length-3 window;
  anyMatch short-circuits on the first window with all three odd.
- n < 3 -> range is empty -> anyMatch returns false (no index error).
- Needs `import java.util.stream.IntStream;` if uncommented.
- Time: O(n), Space: O(1) (but slower in practice than the plain loop).
*/
// class Solution {
//     public boolean threeConsecutiveOdds(int[] arr) {
//         return IntStream.range(0, arr.length - 2)
//                         .anyMatch(i -> arr[i] % 2 != 0 && arr[i + 1] % 2 != 0 && arr[i + 2] % 2 != 0);
//     }
// }
