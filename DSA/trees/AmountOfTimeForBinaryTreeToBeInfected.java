package DSA.trees;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class AmountOfTimeForBinaryTreeToBeInfected {
    /*
        You are given the root of a binary tree with unique values, and an integer start. At minute 0, an infection starts from the node with value start.

        Each minute, a node becomes infected if:

        The node is currently uninfected.
        The node is adjacent to an infected node.
        Return the number of minutes needed for the entire tree to be infected.

        

        Example 1:


        Input: root = [1,5,3,null,4,10,6,9,2], start = 3
        Output: 4
        Explanation: The following nodes are infected during:
        - Minute 0: Node 3
        - Minute 1: Nodes 1, 10 and 6
        - Minute 2: Node 5
        - Minute 3: Node 4
        - Minute 4: Nodes 9 and 2
        It takes 4 minutes for the whole tree to be infected so we return 4.
        Example 2:


        Input: root = [1], start = 1
        Output: 0
        Explanation: At minute 0, the only node in the tree is infected so we return 0.
        

        Constraints:

        The number of nodes in the tree is in the range [1, 105].
        1 <= Node.val <= 105
        Each node has a unique value.
        A node with a value of start exists in the tree.
    */
}

  class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
     }
 }
 











/* NOTES & INTUITION
 * Infection spreads through parent and child links, so treat the tree like an undirected graph.
 * First DFS records each node's parent and finds the starting node.
 * Then BFS spreads infection one level per minute, visiting parent, left child, and right child.
 * Process a fixed queue size each round so all nodes in that round share the same infection time.
 * The start node is minute 0; this version counts one extra final round, so return `time - 1`.
 * Time O(n), extra space O(n) for the parent map, queue, and visited set.
 */

class Solution {
    Map<Integer, TreeNode> map = new HashMap<>();
    TreeNode startNode = null;

    public void dfs(TreeNode root, TreeNode parent, int start) {
        if (root == null) return;

        dfs(root.left, root, start);

        map.put(root.val, parent);

        if (root.val == start) {
            startNode = root;
        }

        dfs(root.right, root, start);
    }

    public int amountOfTime(TreeNode root, int start) {
        Set<Integer> visited = new HashSet<>();

        dfs(root, null, start);

        int time = 0;

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(startNode);

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.remove();
                visited.add(node.val);

                TreeNode nodeParent = map.get(node.val);

                if (nodeParent != null && !visited.contains(nodeParent.val)) {
                    visited.add(nodeParent.val);
                    queue.add(nodeParent);
                }

                if (node.right != null && !visited.contains(node.right.val)) {
                    TreeNode nodeRight = node.right;
                    visited.add(nodeRight.val);
                    queue.add(nodeRight);
                }

                if (node.left != null && !visited.contains(node.left.val)) {
                    TreeNode nodeleft = node.left;
                    visited.add(nodeleft.val);
                    queue.add(nodeleft);
                }
            }

            time++;
        }

        return time - 1;
    }
}





// slightly optimized approach


/* NOTES & INTUITION
 * Record each node's parent and locate the start node with DFS; parent links let infection move upward too.
 * BFS from the start, using the queue's current size to process exactly one minute at a time.
 * `visited.add(node)` both marks a node and tells whether it should be queued, preventing revisits.
 * Start `time` at -1, then increment once per BFS level so the first level is minute 0.
 * When the queue is empty, all reachable nodes are infected and `time` is the answer.
 * Time O(n), extra space O(n) for the parent map, queue, and visited set.
 */

// class Solution {

//     Map<TreeNode, TreeNode> parentMap = new HashMap<>();
//     TreeNode startNode = null;

//     public void dfs(TreeNode node, TreeNode parent, int start) {

//         if (node == null) return;

//         parentMap.put(node, parent);

//         if (node.val == start) {
//             startNode = node;
//         }

//         dfs(node.left, node, start);
//         dfs(node.right, node, start);
//     }

//     public int amountOfTime(TreeNode root, int start) {

//         dfs(root, null, start);

//         Queue<TreeNode> queue = new LinkedList<>();
//         Set<TreeNode> visited = new HashSet<>();

//         queue.offer(startNode);
//         visited.add(startNode);

//         int time = -1;

//         while (!queue.isEmpty()) {

//             int size = queue.size();
//             time++;

//             for (int i = 0; i < size; i++) {

//                 TreeNode node = queue.poll();

//                 TreeNode parent = parentMap.get(node);

//                 if (parent != null && visited.add(parent)) {
//                     queue.offer(parent);
//                 }

//                 if (node.left != null && visited.add(node.left)) {
//                     queue.offer(node.left);
//                 }

//                 if (node.right != null && visited.add(node.right)) {
//                     queue.offer(node.right);
//                 }
//             }
//         }

//         return time;
//     }
// }