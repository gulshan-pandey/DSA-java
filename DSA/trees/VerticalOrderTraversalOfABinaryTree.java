package DSA.trees;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VerticalOrderTraversalOfABinaryTree {
    /*
    Given the root of a binary tree, calculate the vertical order traversal of the binary tree.

    For each node at position (row, col), its left and right children will be at positions (row + 1, col - 1) and (row + 1, col + 1) respectively. The root of the tree is at (0, 0).

    The vertical order traversal of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

    Return the vertical order traversal of the binary tree.

    

    Example 1:


    Input: root = [3,9,20,null,null,15,7]
    Output: [[9],[3,15],[20],[7]]
    Explanation:
    Column -1: Only node 9 is in this column.
    Column 0: Nodes 3 and 15 are in this column in that order from top to bottom.
    Column 1: Only node 20 is in this column.
    Column 2: Only node 7 is in this column.
    Example 2:


    Input: root = [1,2,3,4,5,6,7]
    Output: [[4],[2],[1,5,6],[3],[7]]
    Explanation:
    Column -2: Only node 4 is in this column.
    Column -1: Only node 2 is in this column.
    Column 0: Nodes 1, 5, and 6 are in this column.
            1 is at the top, so it comes first.
            5 and 6 are at the same position (2, 0), so we order them by their value, 5 before 6.
    Column 1: Only node 3 is in this column.
    Column 2: Only node 7 is in this column.
    Example 3:


    Input: root = [1,2,3,4,6,5,7]
    Output: [[4],[2],[1,5,6],[3],[7]]
    Explanation:
    This case is the exact same as example 2, but with nodes 5 and 6 swapped.
    Note that the solution remains the same since 5 and 6 are in the same location and should be ordered by their values.
    

    Constraints:

    The number of nodes in the tree is in the range [1, 1000].
    0 <= Node.val <= 1000
    */
}




// DFS Approach

/*
NOTES & INTUITION (record (col, row, val) for every node, sort, then group by col):
- Give each node coordinates: root (0,0), left child (row+1, col-1), right child (row+1, col+1).
- Store one triplet per node: {col, row, val}. Sort the triplets by col, then row,
  then val. That one sort produces the whole required order: columns left to right,
  top to bottom in each column, and smaller value first when two nodes share a position.
- Group by col: walk the sorted list and start a new inner list each time col changes (prev != key).
- The traversal order (pre/in/post) doesn't matter, because the sort decides the final order.
- Compare Integer objects with .equals(), not != (see the bug note in the BFS approach).
- Time O(n log n) for the sort, Space O(n).
*/
class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public void dfs(TreeNode node, int level, int col) {
        if (node == null)
            return;

        list.add(new ArrayList<>(Arrays.asList(col, level, node.val)));
        dfs(node.left, level + 1, col - 1);
        dfs(node.right, level + 1, col + 1);

    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        dfs(root, 0, 0);
        list.sort((a, b) -> {

            if (!a.get(0).equals(b.get(0)))
                return Integer.compare(a.get(0), b.get(0));

            if (!a.get(1).equals(b.get(1)))
                return Integer.compare(a.get(1), b.get(1));

            return Integer.compare(a.get(2), b.get(2));
        });

        int prev = Integer.MIN_VALUE;
        List<List<Integer>> ans = new ArrayList<>();

        for (List<Integer> curr : list) {

            int key = curr.get(0);
            int value = curr.get(2);

            if (key != prev) {
                ans.add(new ArrayList<>());
                prev = key;
            }

            ans.get(ans.size() - 1).add(value);
        }

        return ans;

    }
}








// BFS Approsach

/*
NOTES & INTUITION (same triplet + sort idea, with nodes collected level by level):
- The queue holds {col, row, node}. Object[] lets it mix ints with a TreeNode
  (a small Pair/record class would be cleaner).
- BFS visits nodes top to bottom, but you STILL need to sort by col, row and val.
  BFS doesn't order nodes that share a position by value, and it doesn't group columns.
- BUG to remember: a.get(0) != b.get(0) compares Integer REFERENCES. Java caches
  Integers only from -128 to 127, so with a deep tree (row > 127) two equal values
  can look different. Integer.compare then returns 0 and the row/val tiebreakers are
  skipped. Use .equals() or compare int values instead, as the DFS version does.
- Time O(n log n), Space O(n).
*/




// class Solution {

//     public List<List<Integer>> verticalTraversal(TreeNode root) {

//         if (root == null)
//             return new ArrayList<>();

//         Queue<Object[]> queue = new LinkedList<>();
//         List<List<Integer>> list = new ArrayList<>();

//             queue.add(new Object[]{0,0,root});

//         while(!queue.isEmpty()){
//             Object[] curr = queue.remove();
//             int col = (int) curr[0];
//             int level = (int) curr[1];
//             TreeNode node = (TreeNode) curr[2];

//             list.add(new ArrayList<>(Arrays.asList(col,level,node.val)));

//             if(node.left != null) {
//                 queue.add(new Object[]{col-1,level+1,node.left});
//             }
//             if(node.right != null) {
//                 queue.add(new Object[]{col+1,level+1,node.right});
//             }



//         }

//         list.sort((a,b) -> {
//             if(a.get(0)!= b.get(0)){
//                return  Integer.compare(a.get(0),b.get(0));
//             }

//             if(a.get(1)!= b.get(1)){
//                 return Integer.compare(a.get(1),b.get(1));
//             }
//             return  Integer.compare(a.get(2),b.get(2));
//         });

//         int prev = Integer.MIN_VALUE;
//         List<List<Integer>> ans = new ArrayList<>();

//         for(List<Integer> curr: list ){
//             int key = curr.get(0);
//             int val = curr.get(2);

//             if(key != prev){
//                 ans.add(new ArrayList<>());
//                 prev = key;
//             }
//                 ans.get(ans.size()-1).add(val);
            
//         }

//         return ans;


//     }
// }