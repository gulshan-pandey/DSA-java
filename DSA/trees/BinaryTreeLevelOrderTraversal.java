package DSA.trees;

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

    /*
    NOTES & INTUITION (BFS + queue size):
    - Queue (FIFO) visits nodes level by level, left to right.
    - At the start of each loop, queue holds EXACTLY one full level.
    - `size = queue.size()` freezes that count, so the for-loop processes only
      the current level while its children get queued for the next level.
    - Build a new `level` list per pass and add it to ans.
    - root == null -> return empty list.
    - Time: O(n), Space: O(w) where w = max width of the tree.
    - This template solves many problems: max depth, right side view,
      level averages, zigzag order, etc.
    */
    
    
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

/*
NOTES & INTUITION (BFS + null marker):
- A `null` in the queue acts as an "end of level" marker.
- Start with [root, null].
- Polling a real node -> add to current level, enqueue its children.
- Polling null -> current level is complete: save it, start a new list,
  and push another null to mark the end of the NEXT level.
- If the queue is empty after polling null -> all levels done, break
  (otherwise you'd keep adding null forever = infinite loop).
- Time: O(n), Space: O(w). Works, but the size-based version is cleaner.
*/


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







// DFS APProach

/*
NOTES & INTUITION (DFS / Recursion):
- No queue needed. Pass the current depth (`level`) down the recursion instead.
- `level` is the index of that node's list in ans (root = 0, its children = 1, ...).
- `ans.size() == level` means this is the first time we've reached this depth,
  so create a new list for it.
- Then add node.val to ans.get(level).
- Recurse LEFT before RIGHT (preorder), so within each level the values are
  still appended left to right, which is the order BFS gives.
- The lists fill in depth-first, not level by level, but each list ends up correct.
- Time: O(n). Space: O(h) recursion stack, where h = tree height
  (O(n) for a skewed tree).
- Note: `ans` is an instance field. If the same Solution object is reused,
  clear it first or declare it inside levelOrder().
*/


// class Solution {
//     List<List<Integer>> ans  = new ArrayList<>();

//     public void dfs(TreeNode node, int level, List<List<Integer>> ans ){
//         if(node == null) return;
//         if(ans.size() == level) ans.add(new ArrayList<>());

//         ans.get(level).add(node.val);

//         dfs(node.left,level+1, ans);
//         dfs(node.right,level+1, ans);



//     }


//     public List<List<Integer>> levelOrder(TreeNode root) {

//         dfs(root, 0, ans);

//         return ans;


//     }
// }


 

        




