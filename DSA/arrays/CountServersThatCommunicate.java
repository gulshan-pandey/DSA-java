package DSA.arrays;

public class CountServersThatCommunicate {
    /*
    You are given a map of a server center, represented as a m * n integer matrix grid, where 1 means that on that cell there is a server and 0 means that it is no server. Two servers are said to communicate if they are on the same row or on the same column.

    Return the number of servers that communicate with any other server.

    

    Example 1:



    Input: grid = [[1,0],[0,1]]
    Output: 0
    Explanation: No servers can communicate with others.
    Example 2:



    Input: grid = [[1,0],[1,1]]
    Output: 3
    Explanation: All three servers can communicate with at least one other server.
    Example 3:



    Input: grid = [[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]
    Output: 4
    Explanation: The two servers in the first row can communicate with each other. The two servers in the third column can communicate with each other. The server at right bottom corner can't communicate with any other server.
    

    Constraints:

    m == grid.length
    n == grid[i].length
    1 <= m <= 250
    1 <= n <= 250
    grid[i][j] == 0 or 1
    */
}




/* NOTES & INTUITION
 * A server communicates if another server shares its row or column.
 * First pass: count servers in every row and every column.
 * Second pass: count a server only when its row count or column count is at least 2.
 * This counts each communicating server once, even if it has partners in both directions.
 * Time O(rows * columns); extra space O(rows + columns).
 */class Solution {
    public int countServers(int[][] grid) {
        int servers=0;
        int n = grid.length;
        int m = grid[0].length;
        int [] idxRowCount = new int[n];
        int [] idxColCount = new int[m];

        for(int row =0; row<n; row++){
            for(int col =0; col<m; col++){
                if(grid[row][col]==1){
                    idxRowCount[row]++;
                    idxColCount[col]++;
                }
            }
        }

        for(int row =0; row<n; row++){
            for(int col =0; col<m; col++){
                if(grid[row][col]==1 && (idxRowCount[row]>=2 ||idxColCount[col]>=2)){
                    
                    servers++;
                }
            }
        }

        return servers;
    }
}