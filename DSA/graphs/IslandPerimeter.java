package DSA.graphs;

public class IslandPerimeter {
    /*
    
    You are given row x col grid representing a map where grid[i][j] = 1 represents land and grid[i][j] = 0 represents water.

    Grid cells are connected horizontally/vertically (not diagonally). The grid is completely surrounded by water, and there is exactly one island (i.e., one or more connected land cells).

    The island doesn't have "lakes", meaning the water inside isn't connected to the water around the island. One cell is a square with side length 1. The grid is rectangular, width and height don't exceed 100. Determine the perimeter of the island.

    

    Example 1:


    Input: grid = [[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]
    Output: 16
    Explanation: The perimeter is the 16 yellow stripes in the image above.
    Example 2:

    Input: grid = [[1]]
    Output: 4
    Example 3:

    Input: grid = [[1,0]]
    Output: 4
    */
}



//DFS Approach

/*
NOTES & INTUITION (flood fill the island, count every step that falls off land):
- Each perimeter edge is a land cell side that touches water or the grid border.
  So when dfs steps from land into water or out of bounds, count++ (one edge).
- Order of checks matters. Check out-of-bounds / water (count++) BEFORE the
  visited (-1) check. A visited neighbour is land, so it is NOT an edge.
- Mark grid[i][j] = -1 before recursing, so no cell is visited twice (no
  infinite loop, no double counting).
- There is exactly one island, so start dfs from the first 1 and return.
- Time O(m*n), Space O(m*n) recursion stack in the worst case. It modifies the input grid.
*/

// class Solution {
//     int count =0;

//     public void dfs(int [][] grid, int i, int j){
//         if(i<0 || j<0 || i>= grid.length|| j>= grid[0].length || grid[i][j]==0) {
//             count++;
//             return;
//         }
//         if(grid[i][j]==-1) return;
//         grid[i][j]=-1;
//         dfs(grid, i+1,j);
//         dfs(grid, i-1,j);
//         dfs(grid, i,j-1);
//         dfs(grid, i,j+1);
//     }
//     public int islandPerimeter(int[][] grid) {
        
//         for(int i=0; i<grid.length; i++){
//             for(int j = 0; j<grid[0].length; j++){
//                 if(grid[i][j]==1){

//                     dfs(grid,i,j);
//                     return count;
//                 }
//             }
//         }
//         return count;
        
//     }
// }






// BFS

/*
NOTES & INTUITION (same counting idea, with a queue instead of recursion):
- For every land cell taken from the queue, look at its 4 neighbours (dirs array).
  A neighbour that is out of bounds or water -> peri++.
- Mark a cell -1 when it is ADDED to the queue, not when it is removed. Otherwise
  the same cell can be added twice.
- The break only exits the inner loop. That is still fine: the whole island is now
  -1, so the outer loop finds no more 1s.
- Time O(m*n), Space O(m*n) for the queue. Avoids stack overflow on big islands.
*/


// class Solution {
//     int peri =0;

//     public void bfs(int[][]grid, int[][] dirs, int i, int j){

//         Queue<int[]> queue = new LinkedList<>();

//         queue.add(new int[]{i,j});
//         grid[i][j] =-1;
//         while(!queue.isEmpty()){
//             int[] curr = queue.remove();
//             int curri = curr[0]; 
//             int currj = curr[1]; 

//             for(int[] dir : dirs){
//                 int newi = curri+dir[0];
//                 int newj = currj+dir[1];

//                 if(newi<0 || newi>=grid.length || newj<0 || newj >=grid[0].length || grid[newi][newj]==0){
//                     peri++;
//                     continue;
//                 }
//                 if( grid[newi][newj]==-1) continue;

//                    if (grid[newi][newj] == 1) {
//                     queue.add(new int[]{newi, newj});
//                     grid[newi][newj] = -1;
//                 }
                


//             }
//         }

//     }

//     public int islandPerimeter(int[][] grid) {

//         int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

//             for(int i=0; i<grid.length; i++){
//                 for(int j = 0; j<grid[0].length; j++){
//                     if(grid[i][j]==1){
//                         bfs(grid,dirs,i,j);
//                         break;
//                     }

//                 }
//             }
//             return peri;
      


// }
// }





//Approach-3 (Iterative)
//T.C : O(m*n)
//S.C : O(1)

/*
NOTES & INTUITION (no traversal needed, just check each land cell's 4 sides):
- Perimeter is a local property. Each land cell adds 1 for every side whose
  neighbour is water or outside the grid. No graph traversal is needed.
- Short-circuit: put the bounds check first (i-1 < 0 || grid[i-1][j] == 0), so the
  grid access never goes out of bounds.
- Alternative formula: perimeter = 4 * land - 2 * (shared edges). Count only the
  right and down neighbours so each shared edge is counted once.
- Best approach: O(m*n) time, O(1) space, the input is not modified, and it works
  even with many islands.
*/
class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int perimeter = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0)
                    continue;
                
                if (i - 1 < 0 || grid[i - 1][j] == 0) // up
                    perimeter++;
                
                if (i + 1 >= m || grid[i + 1][j] == 0) // down
                    perimeter++;
                
                if (j - 1 < 0 || grid[i][j - 1] == 0) // left
                    perimeter++;
                
                if (j + 1 >= n || grid[i][j + 1] == 0) // right
                    perimeter++;
            }
        }
        
        return perimeter;
    }
}