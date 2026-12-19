package DSA.trees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;


public class AllNodesDistanceKInBinaryTree {
    /*
    Given the root of a binary tree, the value of a target node target, and an integer k, return an array of the values of all nodes that have a distance k from the target node.

        You can return the answer in any order.

        

        Example 1:


        Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
        Output: [7,4,1]
        Explanation: The nodes that are a distance 2 from the target node (with value 5) have values 7, 4, and 1.
        Example 2:

        Input: root = [1], target = 1, k = 3
        Output: []
        

        Constraints:

        The number of nodes in the tree is in the range [1, 500].
        0 <= Node.val <= 500
        All the values Node.val are unique.
        target is the value of one of the nodes in the tree.
        0 <= k <= 1000
    */
}
  class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode(int x) { val = x; }
 }





/*
    Intuition & notes - parent map + BFS:
    A tree node normally only points down, but from the target we must also be able to move up.
    First use DFS to record every node's parent. Then BFS from target through left, right, and parent.
    Each BFS level represents one edge of distance; after k levels, the queue contains exactly the answer.
    A visited set prevents revisiting nodes after parent links make the traversal bidirectional.
    Time: O(n). Extra space: O(n) for the parent map, queue, and visited set.
*/

class Solution {
    Map<Integer, TreeNode> map = new HashMap<>();

    public void dfs(TreeNode root, TreeNode parent) {
        if (root == null)
            return;

        map.put(root.val, parent);
        dfs(root.left, root);
        dfs(root.right, root);
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        dfs(root,null);

        queue.add(target);
        visited.add(target);

        for (int i = 0; i < k; i++) {

            int size = queue.size();
            while (size-- > 0) {
                TreeNode node = queue.remove();
                if (node.left != null && visited.add(node.left)) {
                    queue.add(node.left);
                }
                if (node.right != null && visited.add(node.right)) {
                    queue.add(node.right);
                }

                TreeNode parent = map.get(node.val);

                if (parent != null && visited.add(parent)) {
                    queue.add(parent);
                }
            }
        }

        for (TreeNode n : queue) {
            ans.add(n.val);
        }
        return ans;

    }
}











