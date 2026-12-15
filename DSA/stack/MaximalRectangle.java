package DSA.stack;

import java.util.Stack;

public class MaximalRectangle {
    /**
     * https://leetcode.com/problems/maximal-rectangle/description/
     * Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's and return its area.

 

        Example 1:


        Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
        Output: 6
        Explanation: The maximal rectangle is shown in the above picture.


        Example 2:

        Input: matrix = [["0"]]
        Output: 0
        Example 3:

        Input: matrix = [["1"]]
        Output: 1
     * 
     */
}


/**
 * prerequisite is to solve the largest rectangle in histogram problem: 
 * Note: use prefix sum for every row in the matrix to compute the bar height of the every row and this will convert the problem into largest rectangle in histogram for every row,
 *  then find the maximum area among all the rows
 */



/*
NOTES & INTUITION (Row-wise histogram + Largest Rectangle in Histogram):
- psum[i][j] = number of consecutive '1's ending at row i in column j
  (reset to 0 on a '0'). Each row is then a histogram "standing" on that row.
- Any all-1 rectangle has a bottom row; its best area is found by the
  histogram solver on that row -> answer = max over all rows.
- Gotcha: matrix holds chars, compare with '1' not 1.
- Could use a single int[n] heights array updated row by row instead of the
  full m x n psum (Space O(n)).
- Time: O(m * n), Space: O(m * n) for psum + O(n) stack.
*/
class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;

        int maxArea = 0;
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] psum = new int[m][n];

        // Step 1: Build the histogram heights for each column
        for(int i =0; i<m; i++){
            for(int j =0; j<n; j++){
                if(matrix[i][j]=='1'){
                    psum[i][j] = (i == 0 ? 1: psum[i-1][j]+1);
                }else {
                    psum[i][j] = 0;
                }
            }
        }

        // Step 2: Calculate the maximum rectangle area for each row's histogram
        for(int i=0; i<m; i++){
            maxArea = Math.max(maxArea, maxAreaHistogram(psum[i]));
        }

        return maxArea;
    }



    /*
    NOTES & INTUITION (maxAreaHistogram - monotonic increasing stack):
    - Stack keeps indices with increasing heights. When arr[i] is smaller than
      the top, the top bar can't extend further right -> pop and compute it.
    - For the popped bar: nse = i (next smaller on the right), pse = new top
      (previous smaller on the left, -1 if empty); width = nse - pse - 1.
    - After the loop, leftover bars extend to the end -> nse = n.
    - Each index pushed/popped once -> Time: O(n), Space: O(n).
    */
    // Helper method to calculate the maximum rectangle area in a histogram
    public int maxAreaHistogram(int [] arr){
        int maxArea=0;
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;

        for(int i =0; i<n; i++){
            while(!stack.isEmpty() && arr[stack.peek()]>arr[i]){
                int element = stack.pop();
                int pse = stack.empty()? -1: stack.peek();
                int nse =i;
                maxArea = Math.max(maxArea, arr[element]*(nse- pse-1));
            }
            stack.push(i);
        }

        while(!stack.isEmpty()){
            int element = stack.pop();
            int nse = n;
            int pse = stack.isEmpty()? -1:stack.peek();
            maxArea = Math.max(maxArea,arr[element]*(nse-pse-1));
        }

        return maxArea;
    }
}
