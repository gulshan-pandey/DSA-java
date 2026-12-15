package DSA.trees;

/*
NOTES & INTUITION (Binary Search Tree implementation - key concepts):
- BST property: left subtree values < node.value < right subtree values,
  so inorder traversal gives sorted order.
- Each Node stores its own `height` (used later for balance checks / AVL).
- height(null) = -1 so a leaf gets height max(-1,-1) + 1 = 0.
- Search/insert cost O(h): O(log n) if balanced, O(n) if skewed
  (e.g. inserting already-sorted data makes a linked-list-like tree).
- This plain BST does NOT rebalance itself (that is what AVL rotations add).
*/
public class BST{
   public class Node{
        private int value;
        private int height;
        private Node left;
        private Node right;

        public Node(int value){
            this.value = value;
        }

        public int getValue(){
            return value;
        }
    }

    private Node root;

    public BST(){

    }

    public int height(Node node){
        if(node==null){
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty(){
        return root == null;
    }
     
    
    /*
    NOTES & INTUITION (recursive insert):
    - Public insert calls the private recursive one with root and re-assigns root
      (needed when the tree is empty).
    - Recursion returns the (possibly new) subtree root, which is attached back via
      node.left = ... / node.right = ... -> no parent pointers needed.
    - Duplicates are silently ignored (value == node.value matches neither if).
    - Height is recomputed on the way back up the recursion.
    - Time: O(h) per insert, populate() is O(n * h). Space: O(h) recursion stack.
    */
    public void insert(int value){
        root = insert(value, root);
    }

    private Node insert(int value, Node node){
        if(node==null){
            node= new Node(value);
            return node;
        }
        if(value<node.value){
            node.left =insert(value, node.left);
        }
        if(value > node.value){
            node.right = insert(value, node.right);
        }

        node.height = Math.max(height(node.left),height(node.right)) +1;
        return node;
    }

    public void populate(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            this.insert(nums[i]);
        }
    }
    

    /*
    NOTES & INTUITION (balanced check + display):
    - A tree is height-balanced if at EVERY node |height(left) - height(right)| <= 1
      AND both subtrees are balanced (checked recursively).
    - Uses the stored heights, so each node is O(1) -> Time: O(n), Space: O(h).
    - display() is a preorder traversal (node, left, right) printing a label
      describing each node's parent and side.
    */
    public boolean balanced(){
        return balanced(root);
    }

    private boolean balanced(Node node) {
        if(node== null){
            return true;
        }
        return Math.abs(height(node.left)-height(node.right))<=1 && balanced(node.left) && balanced(node.right);
    }
    
    


    public void display(){
        display(this.root, "Root Node:");
    }
    private void display(Node node, String details){
        if(node == null){
             return;
        }

        System.out.println(details + node.value);
        display(node.left, " Left Node of " + node.value + " : ");
        display(node.right, " Right Node of "+ node.value + " : ");
    }




    public static void main(String[] args) {
        
        BST tree = new BST();
        int [] nums = {5,2,7,1,4,6,9,8,3,10};
        tree.populate(nums);
        tree.display();
    }
}