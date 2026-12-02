package DSA;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal{

}

/**
 * Given the root of a binary tree, return the level order traversal of its nodes' values. (i.e., from left to right, level by level).

 

    Example 1:


    Input: root = [3,9,20,null,null,15,7]
    Output: [[3],[9,20],[15,7]]
    Example 2:

    Input: root = [1]
    Output: [[1]]
    Example 3:

    Input: root = []
    Output: []
    

    Constraints:

    The number of nodes in the tree is in the range [0, 2000].
    -1000 <= Node.val <= 1000
 

 */

    // ---------------------solution----------------------------


    // 2 approaches to solve this problem:
    // both uses BFS ie Queue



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


    
    
    // simpler soltion that uses size of queue to determine the level of tree 
    
    
    class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) {
    
            Queue<TreeNode> queue = new LinkedList<>();
            List<List<Integer>> ans = new ArrayList<>();
            if(root ==null) return ans;
    
            queue.offer(root);
    
            while(!queue.isEmpty()){
                int size = queue.size();
    
                List<Integer> level = new ArrayList<>();
    
                for(int i = 0; i<size; i++){
    
                TreeNode node = queue.poll();
                level.add(node.val);
    
                if(node.left != null) {
                    queue.add(node.left);
                }
    
                if(node.right != null){
                    queue.add(node.right);
                }
                
                }
                ans.add(level);
            }
    
            return ans;
    
            
        }
    }
    
    
            




//     // 2nd approach that uses null to determine the level of tree


// class Solution {
//     public List<List<Integer>> levelOrder(TreeNode root) {

//         Queue<TreeNode> queue = new LinkedList<>();
//         List<List<Integer>> ans = new ArrayList<>();

//         if (root == null)
//             return ans;
//         List<Integer> level = new ArrayList<>();
//         TreeNode node = root;
//         queue.offer(node);
//         queue.offer(null);

//         while (!queue.isEmpty()) {
//             node = queue.poll();

//             if (node == null) {
//                 ans.add(level);
//                 level = new ArrayList<>();

//                 if (queue.isEmpty())
//                     break;
//                 queue.offer(null);
//             } else {
//                 level.add(node.val);

//                 if (node.left != null) {
//                     queue.offer(node.left);
//                 }
//                 if (node.right != null) {
//                     queue.offer(node.right);
//                 }
//             }

//         }
//         return ans;

//     }
// }




