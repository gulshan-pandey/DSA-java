package DSA.trees;

public class PathSum {
    
}





/*
    Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.

        A leaf is a node with no children.

        

        Example 1:


        Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
        Output: true
        Explanation: The root-to-leaf path with the target sum is shown.
        Example 2:


        Input: root = [1,2,3], targetSum = 5
        Output: false
        Explanation: There are two root-to-leaf paths in the tree:
        (1 --> 2): The sum is 3.
        (1 --> 3): The sum is 4.
        There is no root-to-leaf path with sum = 5.
        Example 3:

        Input: root = [], targetSum = 0
        Output: false
        Explanation: Since the tree is empty, there are no root-to-leaf paths.
*/





/*
    NOTES & INTUITION (Path Sum - DFS / Recursion):

    1. Idea: Walk every root-to-leaf path using DFS, carrying the running sum down the tree.
    2. Pass the sum BY VALUE (int) -> each recursive call gets its own copy, so there is
       no need to "undo"/backtrack when returning to the parent.
    3. Check the sum ONLY at a leaf (left == null && right == null), since the path must
       end at a leaf, not at any random node.
    4. node == null -> return false: an empty subtree has no path (this also handles root = []).
    5. Answer = left || right -> a valid path in EITHER subtree is enough.
       (Tip: `return helper(left) || helper(right)` short-circuits and skips the right
       subtree if the left one already found the answer.)
    6. Alternative trick: subtract instead of add -> helper(node, target - node.val),
       and at a leaf check target == node.val (no extra sum variable needed).
    7. Time: O(n) - each node visited once. Space: O(h) recursion stack
       (h = tree height; O(log n) balanced, O(n) skewed).
    8. The commented version below uses a global `result` flag + early return
       instead of returning booleans - same logic, different style.
*/




class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        int sum =0;
      return  helper(root, targetSum,sum);

    }


    public boolean helper(TreeNode node, int target, int sum){

        if(node== null ){
            return false;
        } 

            
            sum += node.val;
            if(node.left == null && node.right == null){
                return sum == target;
            }
            boolean leftsubtree = helper(node.left,target,sum);
            boolean rightsubtree = helper(node.right,target,sum);
        

        return leftsubtree || rightsubtree ;

    }
}




// class Solution {
//         boolean result = false;

//     private void helper(TreeNode node, int sum, int target){

//         if(node == null) return ;
//         if(result) return;

//         sum+= node.val;

//         if(node.left == null && node.right == null){
//             if(sum == target) {
//                 result = true;
//                 return;
//             }
//         }


//         helper(node.left, sum, target);
//         helper(node.right, sum, target);

//     }
//     public boolean hasPathSum(TreeNode root, int targetSum) {

//         helper(root, 0, targetSum);

//         return result;
//     }
// }

