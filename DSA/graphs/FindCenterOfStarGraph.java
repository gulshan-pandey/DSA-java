package DSA.graphs;

import java.util.HashMap;
import java.util.Map;

public class FindCenterOfStarGraph{

    /*
    There is an undirected star graph consisting of n nodes labeled from 1 to n. A star graph is a graph where there is one center node and exactly n - 1 edges that connect the center node with every other node.

    You are given a 2D integer array edges where each edges[i] = [ui, vi] indicates that there is an edge between the nodes ui and vi. Return the center of the given star graph.

    

    Example 1:


    Input: edges = [[1,2],[2,3],[4,2]]
    Output: 2
    Explanation: As shown in the figure above, node 2 is connected to every other node, so 2 is the center.
    Example 2:

    Input: edges = [[1,2],[5,1],[1,3],[1,4]]
    Output: 1
    

    Constraints:

    3 <= n <= 105
    edges.length == n - 1
    edges[i].length == 2
    1 <= ui, vi <= n
    ui != vi
    The given edges represent a valid star graph.
        
    */
}




/* NOTES & INTUITION
 * In a star, the center touches every other node, so its degree is n - 1.
 * Count how many edges touch each node; the center's count equals `edges.length`.
 * Return that node. This scans all edges and stores degrees: O(n) time and O(n) space.
 */

class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int[] entry : edges){
            map.put(entry[0],map.getOrDefault(entry[0],0)+1);
            map.put(entry[1],map.getOrDefault(entry[1],0)+1);
        }

        for(var entry : map.entrySet()){
            if(entry.getValue() ==  edges.length) return entry.getKey();
        }

        return -1;
    }
}



/* NOTES & INTUITION
 * Every edge in a star contains the center, so the first two edges must share one endpoint.
 * Compare their four endpoints; the shared value is the center.
 * Only two edges are checked, so time and extra space are both O(1).
 */

// class Solution {

//     public int findCenter(int[][] edges) {
//         int[] firstEdge = edges[0];
//         int[] secondEdge = edges[1];

//         return (firstEdge[0] == secondEdge[0] || firstEdge[0] == secondEdge[1])
//             ? firstEdge[0]
//             : firstEdge[1];
//     }
// }