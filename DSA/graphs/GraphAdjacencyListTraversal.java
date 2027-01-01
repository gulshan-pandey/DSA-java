package DSA.graphs;

import java.util.ArrayList;

public class GraphAdjacencyListTraversal {
    /*
    Given an undirected graph with V nodes represented by 2d array edges[][], create and return an adjacency list of the graph. 0-based indexing is followed everywhere.

        Example 1:

        Input: V = 5, edges = [[0,1], [0,4], [4,1], [4,3], [1,3], [1,2], [3,2]]

        Output: [[1, 4], [0, 2, 3, 4], [1, 3], [1, 2, 4], [0, 1, 3]]
        Explanation:
        Node 0 is connected to 1 and 4.
        Node 1 is connected to 0,2,3 and 4.
        Node 2 is connected to 1 and 3.
        Node 3 is connected to 1,2 and 4.
        Node 4 is connected to 0,1 and 3.
        Input: V = 4, edges = [[0,3], [0,2], [2,1]]
        
        Output: [[2,3], [2], [0,1], [0]]
        Explanation:
        Node 0 is connected to 2 and 3.
        Node 1 is only connected to 2.
        Node 2 is connected to 0 and 1.
        Node 3 is only connected to 0.
        Constraints:

        1 ≤ V ≤ 105
        0 ≤ edges.size() ≤ 105
        0 ≤ edges[i][j] < V
        edges[i].size() = 2
     */
 }


// by mkaing a adjacency list from the edges given in the input

/* NOTES & INTUITION
 * Create one empty neighbor list for every vertex first, including isolated vertices.
 * For each undirected edge (u, v), add v to u's list and u to v's list.
 * This stores only direct neighbors, making graph traversal easy later.
 * Building the list takes O(V + E) time and O(V + E) space.
 * 
 * 
 */
class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
        // code here
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        for(int i =0; i<V; i++){
            adj.add(new ArrayList<>());
        }
        
        for(int i =0; i<edges.length; i++){
            int[] entry = edges[i];
            
            adj.get(entry[0]).add(entry[1]);
            adj.get(entry[1]).add(entry[0]);
        }
        
        
        return adj;
    }
}