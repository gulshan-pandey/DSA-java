package DSA.graphs;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {
    /*

    Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), return the number of islands.

    An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.


    Example 1:

    Input: grid = [
    ["1","1","1","1","0"],
    ["1","1","0","1","0"],
    ["1","1","0","0","0"],
    ["0","0","0","0","0"]
    ]
    Output: 1
    Example 2:

    Input: grid = [
    ["1","1","0","0","0"],
    ["1","1","0","0","0"],
    ["0","0","1","0","0"],
    ["0","0","0","1","1"]
    ]
    Output: 3
 
    
    */
}


// for this approach the DFS approach is far more eazyyyyyyyyyyyyyyyyyy


/*
NOTES & INTUITION (BFS flood fill, count connected components):
- Each time the outer loops hit an unvisited '1', that's a NEW island -> count++,
  then BFS from it to "sink" the whole island (mark all connected land as '0').
- Marking '0' when ADDING to the queue (not when removing) prevents the same cell
  from being queued twice.
- dirs = 4 neighbours (right, down, left, up); the 4 `continue` checks are just
  bounds checking, then skip water/visited.
- The `size` level loop isn't needed here (no level counting) but does no harm.
- Gotcha: modifies the input grid (use a visited[][] if that's not allowed).
- Time: O(m*n), Space: O(min(m, n)) for the BFS queue (worst case O(m*n)).
*/
class Solution {

        public void bfs(char [][] grid, int r, int c, int [][] dirs){

            Queue<int[]> queue = new LinkedList<>();

            queue.add( new int[] {r,c});
            // it is visited now, so makring it as water
            grid[r][c] = '0';
            
            while(!queue.isEmpty()){
                int size = queue.size();

                for(int i =0; i<size; i++){
                    int[] cur = queue.remove();

                    int cR = cur[0];
                    int cC = cur [1];

                    for( int[]dir : dirs){

                        int nR = cR + dir[0];
                        int nC = cC + dir[1];

                        if(nR >= grid.length){
                            continue;
                        }

                        if(nC >=grid[0].length){
                            continue;
                        }

                        if(nC < 0 ){
                            continue;
                        }

                        if(nR <0){
                            continue;
                        }

                        if(grid[nR][nC]== '0'){
                            continue;
                        }

                        grid[nR][nC] = '0';

                        queue.add(new int[]{nR, nC});
                    }
                }
            }

        }

    public int numIslands(char[][] grid) {
        int countIslands =0;

        //creating the directions for searching the land and water
        int[][] dir = {
            {0,1},  //right
            {1,0},  // bottom
            {0,-1}, // left
            {-1,0}  //top
        };

        for(int i =0; i<grid.length; i++){
            for(int j =0; j<grid[0].length; j++){

                if(grid[i][j]=='1'){
                    // increase count of island by 1
                    countIslands ++;

                    bfs(grid,i,j,dir);
                }
            }
        }



    return countIslands;
    }
}




// DFS Approach


/*
NOTES & INTUITION (DFS flood fill with direction array):
- Same counting idea: every unvisited '1' starts a new island, DFS sinks all of it.
- Mark current cell '0' first, then recurse only into in-bounds neighbours that are '1'
  (check BEFORE recursing, so no invalid calls are made).
- Gotcha: recursion depth can reach m*n on one huge island -> possible StackOverflow.
- Time: O(m*n), Space: O(m*n) recursion stack worst case.
*/
// class Solution {

//     public void dfs(char[][] grid, int i, int j, int[][] dirs) {

//         // Mark current land as visited
//         grid[i][j] = '0';

//         for (int[] dir : dirs) {

//             int nR = i + dir[0];
//             int nC = j + dir[1];

//             if ((nR >= 0 && nR < grid.length) &&
//                 (nC >= 0 && nC < grid[0].length) &&
//                 grid[nR][nC] == '1') {

//                 dfs(grid, nR, nC, dirs);
//             }
//         }
//     }

//     public int numIslands(char[][] grid) {

//         int countIslands = 0;

//         int[][] dir = {
//             {0, 1},   // right
//             {1, 0},   // bottom
//             {0, -1},  // left
//             {-1, 0}   // top
//         };

//         for (int i = 0; i < grid.length; i++) {
//             for (int j = 0; j < grid[0].length; j++) {

//                 if (grid[i][j] == '1') {

//                     countIslands++;

//                     dfs(grid, i, j, dir);
//                 }
//             }
//         }

//         return countIslands;
//     }
// }





//DFS silmplest approch



/*
NOTES & INTUITION (simplest recursive DFS):
- Base case does ALL the checks: out of bounds OR water/visited -> return.
  So we can blindly call dfs on all 4 neighbours (i+1, j+1, i-1, j-1).
- Set grid[i][j] = '0' before recursing so we never come back to this cell.
- In numIslands: every '1' found = one island; dfs sinks the rest of it.
- Time: O(m*n), Space: O(m*n) recursion stack worst case.
*/
// class Solution {


//   public void dfs( char[][] grid, int i, int j){
     
//      if(i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j] =='0'){
//         return;
//      }
     
//      grid[i][j] ='0';
//      dfs(grid, i+1, j);
//      dfs(grid, i, j+1);
//      dfs(grid, i-1, j);
//      dfs(grid, i, j-1);
//   }


//     public int numIslands(char[][] grid) {
        
//         int IslandCounts=0;

//         for( int i = 0; i<grid.length; i++){
//             for(int j =0; j <grid[0].length; j++){
//             if(grid[i][j]=='1'){

//                 dfs(grid,i,j);
//                 IslandCounts++;
//             }

//             }
//         }

//         return IslandCounts;
//     }
// }