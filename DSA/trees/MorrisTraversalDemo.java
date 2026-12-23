package DSA.trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Morris traversal visits a tree without recursion or an explicit stack.
 *
 * Idea: when a node has a left child, find the rightmost node in its left
 * subtree (its inorder predecessor). Its right pointer is normally null.
 * Temporarily point it back to the current node. This link is a reminder of
 * where to return after the left subtree is done. When we meet it again,
 * remove the link and continue right. The tree is restored when traversal ends.
 *
 * Inorder order: left, node, right. Visit a node after returning from its left.
 * Preorder order: node, left, right. Visit a node before entering its left.
 *
 * Both methods take O(n) time and O(1) auxiliary space (the returned list is
 * O(n), since it stores the traversal output). Always finish the walk so all
 * temporary links are removed; returning early can leave the input tree changed.
 *
 * Practice:
 * - LeetCode 94: Binary Tree Inorder Traversal
 * - LeetCode 144: Binary Tree Preorder Traversal
 * - LeetCode 230: Kth Smallest Element in a BST
 * - LeetCode 99: Recover Binary Search Tree
 */
public class MorrisTraversalDemo {

    // Small node class so this demo can run by itself.
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Algorithm:
     * 1. If current has no left child, it is next in inorder: visit it, go right.
     * 2. Otherwise find the rightmost node in current.left.
     * 3. If that node's right is null, thread it to current and go left.
     * 4. If it already points to current, remove the thread, visit current, go right.
     */
    static List<Integer> inorderMorris(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // No left subtree remains to visit, so current comes next.
                result.add(current.val);
                current = current.right;
            } else {
                TreeNode predecessor = current.left;

                // Find the rightmost node in the left subtree, or its thread back.
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // First visit: install a temporary return link and go left.
                    predecessor.right = current;
                    current = current.left;
                } else {
                    // Second visit: left side is done. Restore the tree, then visit.
                    predecessor.right = null;
                    result.add(current.val);
                    current = current.right;
                }
            }
        }

        return result;
    }

    /**
     * Algorithm:
     * 1. If current has no left child, visit it and go right.
     * 2. Otherwise find the rightmost node in current.left.
     * 3. On first meeting, visit current, thread predecessor to it, and go left.
     * 4. On returning through the thread, remove it and go right without revisiting.
     */
    static List<Integer> preorderMorris(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // Preorder visits before moving into the right subtree.
                result.add(current.val);
                current = current.right;
            } else {
                TreeNode predecessor = current.left;

                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // First meeting is the preorder visit: node, then left subtree.
                    result.add(current.val);
                    predecessor.right = current;
                    current = current.left;
                } else {
                    // Left subtree is complete; remove the temporary link and go right.
                    predecessor.right = null;
                    current = current.right;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        /*
         *        4
         *       / \
         *      2   6
         *     / \ / \
         *    1  3 5  7
         *
         * Inorder:  left, node, right  -> [1, 2, 3, 4, 5, 6, 7]
         * Preorder: node, left, right  -> [4, 2, 1, 3, 6, 5, 7]
         */
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);

        System.out.println("Inorder:  " + inorderMorris(root));
        // Inorder restores its threads, so the same tree is safe to traverse again.
        System.out.println("Preorder: " + preorderMorris(root));
    }
}
