package DSA.trees;

public class CountCompleteTreeNodes {
    /*
    Given the root of a complete binary tree, return the number of the nodes in the tree.

    According to Wikipedia, every level, except possibly the last, is completely filled in a complete binary tree, and all nodes in the last level are as far left as possible. It can have between 1 and 2h nodes inclusive at the last level h.

    Design an algorithm that runs in less than O(n) time complexity.

    

    Example 1:


    Input: root = [1,2,3,4,5,6]
    Output: 6
    Example 2:

    Input: root = []
    Output: 0
    Example 3:

    Input: root = [1]
    Output: 1
    

    Constraints:

    The number of nodes in the tree is in the range [0, 5 * 104].
    0 <= Node.val <= 5 * 104
    The tree is guaranteed to be complete.
     */
}


/*
NOTES & INTUITION (use the "complete tree" property):
- Go all the way left to get leftHeight, and all the way right to get rightHeight.
- If both are equal, the tree is a PERFECT tree (every level full).
  Nodes = 2^h - 1. No need to visit anything inside.
- If they're not equal, count normally: 1 + count(left) + count(right).
- Why it's fast: in a complete tree, at least one of the two children is always
  perfect, so that side is solved instantly by the formula. We only go deep on one side.
- Null node works too: both heights are 0, so 2^0 - 1 = 0.
- Tip: (1 << h) - 1 is the same as 2^h - 1 and avoids Math.pow (double).
- Time: O(log n * log n), which is less than O(n). Space: O(log n) for recursion.
*/


class Solution {
        int count =0;
        public int noOfNodes(TreeNode node){
           int leftDepth = leftHeight(node);
           int rightDepth = rightHeight(node);

           if(leftDepth == rightDepth) return ((int)(Math.pow(2,leftDepth))-1);
           else{
            return 1 +noOfNodes(node.left) + noOfNodes(node.right);
           }
        }

        public int leftHeight(TreeNode node ){
            int height =0;
            while(node!= null){
                height++;
                node = node.left;
            }
            return height;
        }
        public int rightHeight(TreeNode node ){
            int height =0;
            while(node!= null){
                height++;
                node = node.right;
            }
            return height;
        }
        
    public int countNodes(TreeNode root) {
            return noOfNodes(root);
            

    }
}
