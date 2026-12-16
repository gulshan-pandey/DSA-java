package DSA.trees;

public class  DiameterOfBinaryTree{
    

    /*
    Given the root of a binary tree, return the length of the diameter of the tree.

    The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.

    The length of a path between two nodes is represented by the number of edges between them.

    

    Example 1:


    Input: root = [1,2,3,4,5]
    Output: 3
    Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
    Example 2:

    Input: root = [1,2]
    Output: 1
    

    Constraints:

    The number of nodes in the tree is in the range [1, 104].
    -100 <= Node.val <= 100
    */
}



// DFS Approach

/*
NOTES & INTUITION (postorder DFS: return height, update diameter on the way up):
- Every path has one highest node where it turns. A path turning at a node can be
  at most lh + rh edges long (left height + right height).
- So at each node: maxd = max(maxd, lh + rh). The answer is the best of these over
  all nodes, which is why the path need not pass through the root.
- dfs returns the HEIGHT (1 + max(lh, rh)) to the parent, not the diameter. The
  diameter is kept in a global/field variable. Do not mix up the two.
- null returns 0, so lh/rh count nodes down that side, which equals the edges from
  the current node. lh + rh is already in edges, so no -1 is needed.
- Time O(n), each node visited once. Space O(h) for the recursion stack (O(n) when skewed).
*/


class Solution {
    int maxd=0;
    public int diameterOfBinaryTree(TreeNode root) {
        
        dfs(root);

        return maxd;
    }

    public int dfs(TreeNode node){
        if(node == null) return 0;

        int lh = dfs(node.left);
        int rh = dfs(node.right);

        maxd =  Math.max(maxd,lh+rh);
        return 1+ Math.max(lh,rh);

    }
}






// BFS Approach usign level order traversing by fetching height of left and right subtrees and calculating diameter

/*
NOTES & INTUITION (visit every node with BFS, compute its heights separately):
- Same core idea: diameter = max over all nodes of height(left) + height(right).
- The outer BFS only visits every node. height() is a second level-order BFS that
  counts levels.
- Weakness: heights are recomputed from scratch for every node, giving O(n^2) time
  in the worst case (skewed tree). Space O(n) for the queues.
- DFS is better because it computes each height once, bottom-up, and reuses it
  for the parent (O(n)). Remember this as the "brute force -> optimal" step.
*/



// class Solution {
//     public int diameterOfBinaryTree(TreeNode root) {

//         Queue<TreeNode> queue = new LinkedList<>();

//         int dia = 0;
//         queue.add(root);
//         while(!queue.isEmpty()){

//             TreeNode node = queue.remove();

//             int lh = height(node.left);
//             int rh = height(node.right);

//             dia = Math.max(dia,lh+rh);

//             if(node.left != null) queue.add(node.left);
//             if(node.right != null) queue.add(node.right);

//         }

//         return dia;

//     }

//     public int height(TreeNode node){
//         if(node == null) return 0;

//         int height = 0;
//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.add(node);

//         while(!queue.isEmpty()){
//             int size = queue.size();

//             while(size-- >0){
//                 node = queue.remove();

//                 if(node.left!= null) queue.add(node.left);
//                 if(node.right!= null) queue.add(node.right);
//             }
//             height ++;
//         }

//         return height;

//     }
// }



