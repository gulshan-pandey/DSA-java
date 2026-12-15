package DSA.trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AverageOfLevelsInBinaryTree {
    /**
     Given the root of a binary tree, return the average value of the nodes on each level in the form of an array. Answers within 10-5 of the actual answer will be accepted.
    

    Example 1:


    Input: root = [3,9,20,null,null,15,7]
    Output: [3.00000,14.50000,11.00000]
    Explanation: The average value of nodes on level 0 is 3, on level 1 is 14.5, and on level 2 is 11.
    Hence return [3, 14.5, 11].
    Example 2:


    Input: root = [3,9,20,15,7]
    Output: [3.00000,14.50000,11.00000]
    

    Constraints:

    The number of nodes in the tree is in the range [1, 104].
    -231 <= Node.val <= 231 - 1
     */
    
}


/*
NOTES & INTUITION (BFS + queue size):
- Same template as level order traversal. Only the inner work changes:
  instead of collecting a list, keep a running sum for the level.
- `size = queue.size()` gives the number of nodes in the current level.
- Sum their values, then add sum / size as that level's average.
- The sum is a `double`, so it can't overflow even though node values reach
  Integer.MAX_VALUE (an int sum would overflow).
- No null check is needed because there is at least 1 node. If root could be
  null, return an empty list first.
- Time: O(n). Space: O(w), where w = max width of the tree.
*/


class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
         List<Double> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

         TreeNode node = root;
        queue.add(node);
         while(!queue.isEmpty()){
            double avg =0;
            int size = queue.size();
            for(int i =0; i<size; i++){
                node= queue.poll();
                avg+=node.val;
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);

            }
            ans.add(avg/size);

        }
        return ans;

    }
}




// DFS Approach

/*
NOTES & INTUITION (DFS / Recursion):
- No queue. Pass the depth (`level`) down the recursion and use it as an index.
- Keep 2 parallel lists: sum[level] (total of values) and count[level] (number of nodes).
- `level == sum.size()` means this is the first visit to this depth: add a new
  entry (node.val, 1). Otherwise update both lists with set().
- Averages can't be computed during the DFS because a level isn't complete until
  the whole tree is traversed. Divide sum/count in a final loop.
- The sum is stored as a Double, which avoids int overflow.
- Visit order (left/right) doesn't matter here because sum and count don't depend on order.
- Time: O(n). Space: O(h) recursion stack + O(levels) for the lists.
*/





// class Solution {

//     public List<Double> averageOfLevels(TreeNode root) {

//         List<Double> sum = new ArrayList<>();
//         List<Integer> count = new ArrayList<>();

//         List<Double> ans = new ArrayList<>();

//         dfs( root, 0, sum, count);


//         for(int i  =0 ; i<count.size(); i++){
//             ans.add(sum.get(i)/count.get(i));
//         }

//         return ans;




//     }

//     public void dfs(TreeNode node, int level, List<Double> sum, List<Integer> count){

//         if(node == null) return;

//         if(level==sum.size()){
//             sum.add((double) node.val);
//             count.add(1);
//         }else{
//             sum.set(level, sum.get(level) + node.val);
//             count.set(level, count.get(level)+1);
//         }

//         dfs(node.left, level+1, sum, count);
//         dfs(node.right, level+1, sum, count);
//     }

// }