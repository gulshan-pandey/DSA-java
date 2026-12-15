package DSA.trees;

import java.util.LinkedList;
import java.util.Queue;

public class MaximumDepthOfBinaryTree {
    
}


/**
 * Given the root of a binary tree, return its maximum depth.

    A binary tree's maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

    

    Example 1:


    Input: root = [3,9,20,null,null,15,7]
    Output: 3
    Example 2:

    Input: root = [1,null,2]
    Output: 2
    

    Constraints:

    The number of nodes in the tree is in the range [0, 104].
    -100 <= Node.val <= 100
 */


    /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

    
    // by BFS approach using queue we'll calcualte levels and hence the maximum depth of the tree

/*
NOTES & INTUITION (BFS / Level Order):
- Max depth = number of levels in the tree, so just count the levels.
- `size = queue.size()` freezes the count of the CURRENT level; the for-loop
  processes exactly that level while children are queued for the next one.
- depth++ once per while-loop pass = once per level.
- root == null -> 0 (empty tree has no levels).
- Time: O(n), Space: O(w) where w = max width of tree (up to ~n/2 at last level).
*/

class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null) return 0;
        int depth =0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            depth++;
            int size = queue.size();
            for(int i =0; i<size; i++){

               TreeNode node = queue.poll();
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
        }

        return depth;

    }
}




// Using Recursion and DFS

/*
NOTES & INTUITION (DFS, top-down):
- Carry the current depth DOWN the tree (root starts at depth 1).
- At every node update a global `ans = max(ans, depth)`; the deepest node wins.
- depth is passed by value, so no backtracking is needed.
- Time: O(n), Space: O(h) recursion stack (h = height, O(n) if skewed).

Shorter bottom-up alternative (no global variable):
    return root == null ? 0 : 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
  -> depth of a node = 1 + deeper of its two subtrees.
*/


// class Solution {
//      int ans =0;
//     public int maxDepth(TreeNode root) {
        
//         if(root ==null) return 0;
//         TreeNode node = root;

//         helper(node,1);

//         return ans;

//     }

//     public  void helper(TreeNode node, int depth){

//         if(node ==null) return;

//         ans = Math.max(depth, ans);
        
//         helper(node.left,depth+1);
//         helper(node.right,depth+1);
//     }

// }








