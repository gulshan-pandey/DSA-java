package DSA.trees;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreeRightSideView {
    /*
    
    Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.

        

        Example 1:

        Input: root = [1,2,3,null,5,null,4]

        Output: [1,3,4]

        Explanation:



        Example 2:

        Input: root = [1,2,3,4,null,null,null,5]

        Output: [1,3,4,5]

        Explanation:



        Example 3:

        Input: root = [1,null,3]

        Output: [1,3]

        Example 4:

        Input: root = []

        Output: []

        

        Constraints:

        The number of nodes in the tree is in the range [0, 100].
        -100 <= Node.val <= 100
        

    */
    
}

// BFS-- Queue Approach

/*
NOTES & INTUITION (BFS + queue size):
- The right side view is just the LAST node of each level, scanning left to right.
- Use the level order template. `size = queue.size()` marks one level.
- Overwrite `lastval` with every polled node. After the inner loop it holds
  the rightmost value of that level, so add it to ans.
- Alternative: add the value only when i == size - 1.
- Handle root == null first and return an empty list.
- Time: O(n). Space: O(w), where w = max width of the tree.
*/


// class Solution {
//     public List<Integer> rightSideView(TreeNode root) {
//         List<Integer> ans = new ArrayList<>();
//         if(root == null) return ans;

//         Queue <TreeNode> queue = new LinkedList<>();
//         queue.add(root);
//         while(!queue.isEmpty()){
//             int size = queue.size();
//            int lastval = 0;
//             for(int i =0; i<size; i++){
//                 TreeNode  node = queue.remove();
//                 lastval=node.val;

//                 if(node.left != null) queue.add(node.left);
//                 if(node.right != null) queue.add(node.right);
//             }
//             ans.add(lastval);
//         }

//         return ans;

//     }
// }



// DFS- Recursive Approach

/*
NOTES & INTUITION (DFS / Recursion):
- Pass the depth (`level`) down the recursion. We need exactly ONE value per level.
- Visit RIGHT before LEFT, so the first node reached at each depth is the rightmost one.
- `level == ans.size()` means this depth hasn't been seen yet. Add this node:
  it's the visible one. Later nodes at the same depth are hidden behind it.
- The traversal order is the key: going left first would give the LEFT side view.
- A left-subtree node still shows up if the right side is shorter
  (e.g. [1,2,3,4] gives [1,3,4]), because that depth was never reached on the right.
- Time: O(n). Space: O(h) recursion stack, where h = tree height.
*/


class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();

        dfs(root,0,ans);

    return  ans;

    }

    public void dfs(TreeNode node , int level, List<Integer> ans){
        if(node == null) return ;

        if(level == ans.size()){
            ans.add(node.val);
        }
        dfs(node.right,level+1, ans);
        dfs(node.left,level+1,ans);
    }
}