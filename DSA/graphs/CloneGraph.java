package DSA.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class CloneGraph {
    /*
    Given a reference of a node in a connected undirected graph.

        Return a deep copy (clone) of the graph.

        Each node in the graph contains a value (int) and a list (List[Node]) of its neighbors.

        class Node {
            public int val;
            public List<Node> neighbors;
        }
        

        Test case format:

        For simplicity, each node's value is the same as the node's index (1-indexed). For example, the first node with val == 1, the second node with val == 2, and so on. The graph is represented in the test case using an adjacency list.

        An adjacency list is a collection of unordered lists used to represent a finite graph. Each list describes the set of neighbors of a node in the graph.

        The given node will always be the first node with val = 1. You must return the copy of the given node as a reference to the cloned graph.

        

        Example 1:


        Input: adjList = [[2,4],[1,3],[2,4],[1,3]]
        Output: [[2,4],[1,3],[2,4],[1,3]]
        Explanation: There are 4 nodes in the graph.
        1st node (val = 1)'s neighbors are 2nd node (val = 2) and 4th node (val = 4).
        2nd node (val = 2)'s neighbors are 1st node (val = 1) and 3rd node (val = 3).
        3rd node (val = 3)'s neighbors are 2nd node (val = 2) and 4th node (val = 4).
        4th node (val = 4)'s neighbors are 1st node (val = 1) and 3rd node (val = 3).
        Example 2:


        Input: adjList = [[]]
        Output: [[]]
        Explanation: Note that the input contains one empty list. The graph consists of only one node with val = 1 and it does not have any neighbors.
        Example 3:

        Input: adjList = []
        Output: []
        Explanation: This an empty graph, it does not have any nodes.
        

        Constraints:

        The number of nodes in the graph is in the range [0, 100].
        1 <= Node.val <= 100
        Node.val is unique for each node.
        There are no repeated edges and no self-loops in the graph.
        The Graph is connected and all nodes can be visited starting from the given node.
    */
}



class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}










/* NOTES & INTUITION
 * Use DFS to visit each original node and create a matching clone.
 * Store original -> clone in a map before visiting neighbors; this prevents loops on cycles.
 * For each neighbor, reuse its clone if already mapped, otherwise recursively create it.
 * Add only cloned neighbors, so the copied graph never points back to original nodes.
 * Time O(V + E), extra space O(V) for the map and recursion.
 */
// class Solution {
//     Map<Node,Node> map = new HashMap<>();
//     public Node cloneNode(Node node){
//         Node newNode = new Node( node.val);
//         map.put(node,newNode);

//         for(Node neigh : node.neighbors){
//             if(map.containsKey(neigh)){
//                 newNode.neighbors.add(map.get(neigh));
//             }else{
//                 newNode.neighbors.add(cloneNode(neigh));
//             }
//         }

//         return newNode;
//     }

//     public Node cloneGraph(Node node) {

//     if(node == null) return null;

//     return cloneNode(node);    

//     }
// }







// BFS Approach
/* NOTES & INTUITION
 * Start with the input node: create its clone, save the pair in a map, and queue the original.
 * For each original node, create and queue a neighbor's clone only if it is not in the map yet.
 * Always connect the current clone to the neighbor's clone; the map handles cycles and shared neighbors.
 * The queue visits each original node once, while the map keeps every original linked to exactly one clone.
 * Time O(V + E), extra space O(V) for the map and queue.
 */
class Solution {
    Map<Node,Node> map = new HashMap<>();
    public Node cloneGraph(Node node){
        if(node == null) return null;

        Queue<Node> queue = new LinkedList<>();
        Node newNode = new Node(node.val);
        map.put(node,newNode);
        queue.offer(node);
         
         while(!queue.isEmpty()){
            Node curr = queue.poll();

            for(Node neigh : curr.neighbors){
                if(!map.containsKey(neigh)){
                    Node clone = new Node(neigh.val);
                    map.put(neigh,clone);
                    queue.offer(neigh);
                }
                map.get(curr).neighbors.add(map.get(neigh));
            }
         }

         return newNode;


    }
}


