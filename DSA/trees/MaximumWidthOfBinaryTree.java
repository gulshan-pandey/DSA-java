package DSA.trees;

import java.util.LinkedList;
import java.util.Queue;

public class MaximumWidthOfBinaryTree {
    /*
    Given the root of a binary tree, return the maximum width of the given tree.

    The maximum width of a tree is the maximum width among all levels.

    The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

    It is guaranteed that the answer will in the range of a 32-bit signed integer.

    

    Example 1:


    Input: root = [1,3,2,5,3,null,9]
    Output: 4
    Explanation: The maximum width exists in the third level with length 4 (5,3,null,9).
    Example 2:


    Input: root = [1,3,2,5,null,null,9,6,null,7]
    Output: 7
    Explanation: The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
    Example 3:


    Input: root = [1,3,2,5]
    Output: 2
    Explanation: The maximum width exists in the second level with length 2 (3,2).
    

    Constraints:

    The number of nodes in the tree is in the range [1, 3000].
    -100 <= Node.val <= 100
        */
}



/*
NOTES & INTUITION  (Approach 1: BFS + raw heap indexes)
1. Width counts the nulls between the two end nodes, so counting nodes per level is not enough.
   Give every node its position as if the tree were complete (heap indexing):
   left child = 2*i + 1, right child = 2*i + 2.
2. Level-order BFS: fidx = index of the first node (queue.peek()), lidx = index of the last node.
   Width of the level = lidx - fidx + 1. The answer is the max over all levels.
3. Weakness: indexes are never reset, so they double every level. In a skewed tree
   (up to 3000 levels) that is ~2^3000, which overflows int and even long.
   In Java it only "works" because int overflow wraps around and the difference lidx - fidx
   still comes out right. That's luck, not logic, so don't rely on it in an interview.
Time: O(N)   Space: O(N) (queue holds up to one full level)
*/


// class Solution {

//     class pair{
//         TreeNode node;
//         int idx;
//         public pair(TreeNode node, int idx){
//             this.node = node;
//             this.idx  = idx;
//         }
//     }

//     public int widthOfBinaryTree(TreeNode root) {
//         Queue<pair> queue = new LinkedList<>();
//         int ans = 0;

//        queue.add(new pair(root,0));

//         while (!queue.isEmpty()) {
//             int fidx = queue.peek().idx;

//             int lidx = 0;

//             int size = queue.size();

//             for (int k = 0; k < size; k++) {

//                 pair curr = queue.remove();

//                 TreeNode node = curr.node;
//                 int idx = curr.idx;
//                 lidx = idx;                  // will keep updating lidx to the last node's index in this level
//                 if (node.left != null) {
//                     queue.add(new pair(node.left, (2 * idx) + 1));
//                 }

//                 if (node.right != null) {
//                     queue.add(new pair(node.right, (2 * idx) + 2));
//                 }
//             }

//             ans = Math.max(lidx-fidx + 1, ans);
//         }

//         return ans;
//     }
// }









// by using normalization of index

/*
NOTES & INTUITION  (Approach 2: BFS + normalized indexes, the optimal and safe one)
1. Same idea as Approach 1 (heap indexes 2*i+1 / 2*i+2 and level-order BFS). The ONLY change:
   idx = curr.idx - fidx, so the indexes are shifted before making the children's indexes.
2. Why it works: width only needs the DIFFERENCE between the first and last index.
   Subtracting the same fidx from every node in a level keeps every difference the same,
   but makes the level start at 0. The indexes stay small, so there is no overflow.
3. Since the first node is now at 0, width = lidx + 1 (no need for "- fidx").
4. Take fidx with queue.peek() BEFORE the for loop, and save size = queue.size() once,
   so the loop handles exactly one level.
Difference from Approach 1: same O(N) time and space, but the indexes are bounded,
so it is correct by design and not by int wraparound. This is the one to write in interviews.
*/

class Solution {

    class pair{
        TreeNode node;
        int idx;
        public pair(TreeNode node, int idx){
            this.node = node;
            this.idx  = idx;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        Queue<pair> queue = new LinkedList<>();
        int ans = 0;

       queue.add(new pair(root,0));

        while (!queue.isEmpty()) {
            int fidx = queue.peek().idx;

            int lidx = 0;

            int size = queue.size();

            for (int k = 0; k < size; k++) {

                pair curr = queue.remove();

                TreeNode node = curr.node;
                int idx = curr.idx - fidx;
                lidx = idx;
                if (node.left != null) {
                    queue.add(new pair(node.left, (2 * idx) + 1));
                }

                if (node.right != null) {
                    queue.add(new pair(node.right, (2 * idx) + 2));
                }
            }

            ans = Math.max(lidx+ 1, ans);
        }

        return ans;
    }
}
