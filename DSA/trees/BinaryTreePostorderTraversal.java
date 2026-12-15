package DSA.trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BinaryTreePostorderTraversal {
    

}

/**
 * 
 * Given the root of a binary tree, return the postorder traversal of its nodes' values.

    

    Example 1:

    Input: root = [1,null,2,3]

    Output: [3,2,1]

    Explanation:



    Example 2:

    Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

    Output: [4,6,7,5,2,9,8,3,1]

    Explanation:



    Example 3:

    Input: root = []

    Output: []

    Example 4:

    Input: root = [1]

    Output: [1]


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


    //------------Solution using Recursion-------------------

/*
NOTES & INTUITION (Recursion):
- Postorder = LEFT -> RIGHT -> ROOT (root is added LAST).
- Recurse left, recurse right, then add node.val.
- Same template for all 3 traversals; only the position of ans.add() changes
  (pre: before both calls, in: between, post: after).
- Time: O(n), Space: O(h) recursion stack.
*/


// class Solution {
//     public List<Integer> postorderTraversal(TreeNode root) {

//         List<Integer> ans = new ArrayList<>();
//         TreeNode node =  root;
//         helper(node,ans);

//         return ans;

//     }

//     public void helper(TreeNode node , List<Integer> ans){

//         if(node == null) return ;

//         helper(node.left,ans);
//         helper(node.right,ans);
//         ans.add(node.val);

//     }

// }



// solution using 2 stacks -- the intution is to use 2 stacks to reverse the order of nodes and get the postorder traversal
// Stack1 is storing the Tree nodes, we are visiting the node And then popping it out By pushing its left and right child Into that stack. And then on the top of the stack We again pop out the top element and push its Left and right child into it. As soon as we are popping the element from the stack one We are concurrently pushing it into this stack 2 to whom elements we are just popping out from the stack1 And then in the end, when the stack1 gets emptied, We put the stack2 values in a list in a reverse order And then return it

/*
NOTES & INTUITION (2 Stacks):
- Key trick: ROOT -> RIGHT -> LEFT reversed = LEFT -> RIGHT -> ROOT (postorder).
- stack1 generates Root-Right-Left order: push LEFT first, then RIGHT,
  so RIGHT is popped first (stack = LIFO).
- stack2 just collects nodes in that order; popping it reverses it -> postorder.
- `if(node == null) break;` only matters on the 1st pass -> handles empty tree (root = null).
- Time: O(n), Space: O(n) for the two stacks.
- Shortcut: skip stack2 by adding to a list and calling Collections.reverse(list) at the end.
*/


class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        TreeNode node = root;

        stack1.push(node);
        while(!stack1.isEmpty()){
            
            if(node ==null) break;
            node = stack1.pop();
            stack2.push(node);

            if(node.left!= null){
                stack1.push(node.left);
            }

            if(node.right!= null){
                stack1.push(node.right);
            }
        }

        while(!stack2.isEmpty()){
            ans.add(stack2.pop().val);
        }

        return ans;
        
    }
}