package DSA.arrays;

public class MissingAndRepeating {
    /**
     * Given an unsorted array arr of of positive integers. One number 'A' from set {1, 2,....,n} is missing and one number 'B' occurs twice in array. Find numbers A and B.

        Examples

        Input: arr[] = [2, 2]
        Output: 2 1
        Explanation: Repeating number is 2 and smallest positive missing number is 1.

        
        Input: arr[] = [1, 3, 3] 
        Output: 3 2
        Explanation: Repeating number is 3 and smallest positive missing number is 2.

        Expected Time Complexity: O(n)
        Expected Auxiliary Space: O(1)
     */
}



// tutorial--> https://www.youtube.com/watch?v=9P7JDlQp-yo
/*
NOTES & INTUITION (index marking with negative sign):
- Values are 1..n, so value v "maps" to index v-1. Visit each element and flip
  arr[v-1] to negative to mark "v was seen".
- Use Math.abs(arr[i]) because that cell may already have been flipped.
- If arr[v-1] is already negative -> v seen twice -> repeating (ans[0]).
- After the pass, the index i still positive was never marked -> missing = i+1 (ans[1]).
- Output order: [repeating, missing].
- Caveat: modifies the input array (signs). Alternatives: math with sum and
  sum of squares (watch overflow -> long), or XOR.
- Time: O(n), Space: O(1) extra.
*/

class Solve {
    int[] findTwoElement(int arr[]) {
        // code here
        int[] ans =new int[2];
        for(int i=0; i<arr.length; i++){
            int element= Math.abs(arr[i]);
            if(arr[element-1]<0) ans[0]= element;
            else{
                arr[element-1]*=-1;
            }
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i]>0) ans[1] =i+1;
        }
        
        return ans;
    }
}