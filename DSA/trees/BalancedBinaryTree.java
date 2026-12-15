package DSA.trees;

import java.util.LinkedList;
import java.util.Queue;


public class BalancedBinaryTree {
    

    /*
    
    Given a binary tree, determine if it is height-balanced.

 

        Example 1:


        Input: root = [3,9,20,null,null,15,7]
        Output: true
        Example 2:


        Input: root = [1,2,2,3,3,null,null,4,4]
        Output: false
        Example 3:

        Input: root = []
        Output: true
        

    */
}


// BFS Approach

/*
NOTES & INTUITION (BFS + separate height function, top-down):
- Balanced = for EVERY node, |height(left) - height(right)| <= 1.
- Use a queue to visit every node level by level.
- At each node, compute the left and right subtree heights with height().
  If they differ by more than 1, return false right away.
- height() is itself a level order traversal: count the levels using the
  queue size, and the number of levels = the height.
- Empty tree (root == null) -> balanced -> true.
- Drawback: the heights of the same subtrees are measured again at every ancestor.
- Time: O(n^2) worst case (skewed tree), O(n log n) if balanced.
  Space: O(w), where w = max width of the tree.
- The DFS approach below fixes this by computing each height only once (O(n)).
*/



class Solution {
    public boolean isBalanced(TreeNode root) {
        Queue <TreeNode> queue = new LinkedList<>();
        
        if(root == null) return true;

        queue.offer(root);

        while(!queue.isEmpty()){


            TreeNode node = queue.poll();

            int lh = height(node.left);
            int rh = height(node.right);

            if(Math.abs(lh-rh)>1) return false;

            if(node.left != null) queue.add(node.left);
            if(node.right != null) queue.add(node.right);
            

        }

        return true;

    }


    public int height(TreeNode node ){
        Queue <TreeNode> queue = new LinkedList<>();
        if (node == null) return 0;

        int height =0;
        queue.add(node);
        while(!queue.isEmpty()){
            int size =queue.size();
            while( size-- >0){
                 node = queue.poll();

                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
            }
            height ++;
        }

        return height;
    }

}






// DFS Approach

/*
NOTES & INTUITION (DFS / Postorder, bottom-up height):
- Balanced = for EVERY node, |height(left) - height(right)| <= 1.
- Compute heights bottom up (postorder: left, right, then the node), so each
  node gets its children's heights in O(1) instead of recomputing them.
- Return 2 things through one int: the height of a balanced subtree,
  or -1 as a "not balanced" flag.
- Height of a null node is 0. A node's height is max(Lh, Rh) + 1.
- If |Lh - Rh| > 1, return -1. isBalanced() just checks that the result != -1.
- IMPORTANT: -1 must also be propagated up:
      if (Lh == -1 || Rh == -1) return -1;
  Otherwise -1 is treated as a real height and the flag can get lost.
  e.g. [1,2,null,3,null,4]: node 2 returns -1, then the root gets
  |-1 - 0| = 1 and wrongly returns true.
- Bonus: check Lh right after computing it to stop early (skips the right subtree).
- Time: O(n), with each node visited once (the BFS approach above is O(n^2)).
  Space: O(h) recursion stack.
*/




// class Solution {

//     public boolean isBalanced(TreeNode root) {

//         int ans = dfs(root);

//     return ans != -1;



//     }
//     public int dfs(TreeNode node){

//         if(node == null) return 0;

//         int Lh = dfs(node.left);
//         int Rh = dfs(node.right);

//         if(Math.abs(Lh - Rh)>1) return -1;

//         return Math.max(Lh,Rh)+1;


//     }
// }