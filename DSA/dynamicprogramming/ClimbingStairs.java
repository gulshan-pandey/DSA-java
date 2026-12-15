package DSA.dynamicprogramming;

public class ClimbingStairs {
    

    /**
     * 
     * You are climbing a staircase. It takes n steps to reach the top.

        Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

    
        Example 1:

        Input: n = 2
        Output: 2
        Explanation: There are two ways to climb to the top.
        1. 1 step + 1 step
        2. 2 steps


        Example 2:

        Input: n = 3
        Output: 3
        Explanation: There are three ways to climb to the top.
        1. 1 step + 1 step + 1 step
        2. 1 step + 2 steps
        3. 2 steps + 1 step
     */
}


/*
NOTES & INTUITION (Recursion + memoization, top-down DP):
- To reach step n, the last move was either 1 step (from n-1) or 2 steps (from n-2)
  -> ways(n) = ways(n-1) + ways(n-2)  (Fibonacci).
- arr[] caches answers (0 = not computed yet); size 46 because n <= 45.
- Plain recursion without memo is O(2^n) -> TLE.
- Extra base cases (n == 2, n == 3) are not required but harmless.
- Time: O(n), Space: O(n) for memo + recursion stack.
*/
class Solution {
    int[] arr = new int[46];

    public int climbStairs(int n) {

        if (n == 3)    return 3;
        if (n == 2)    return 2;
        if (n == 1)    return 1;
        if (n == 0)    return 1;
        if (arr[n] != 0) return arr[n];
        arr[n] = climbStairs(n - 1) + climbStairs(n - 2);
        return arr[n];
    }
}




/*
NOTES & INTUITION (same memoization, minimal base cases):
- Only n == 0 -> 1 and n == 1 -> 1 are needed; everything else follows from
  ways(n) = ways(n-1) + ways(n-2).
- Memo array is a field so it is shared across recursive calls.
- Time: O(n), Space: O(n).
*/
// class Solution {
// private int[] arr = new int[46]; // Initialize the array outside the method

// public int climbStairs(int n) {
// // Base cases
// if (n == 0) return 1; // There is one way to stay at the ground (do nothing)
// if (n == 1) return 1; // One way to climb one step

// // Check if already computed
// if (arr[n] != 0) return arr[n];

// // Compute the number of ways to climb n stairs
// arr[n] = climbStairs(n - 1) + climbStairs(n - 2);
// return arr[n];
// }
// }



/*
NOTES & INTUITION (bottom-up with two variables):
- Each answer only needs the previous two, so keep just `one` = ways(i) and
  `two` = ways(i-1) instead of a whole array.
- Start one = two = 1 (ways(1) = ways(0) = 1); loop n-1 times shifting forward.
- Time: O(n), Space: O(1).
*/
// class Solution {            // uses O(1) space-----bottom up approach

//     public int climbStairs(int n) {
//         int one = 1, two = 1;
//         for (int i = 0; i < n - 1; i++) {
//             int temp = one;
//             one = one + two;
//             two = temp;
//         }
//         return one;
//     }
// }

