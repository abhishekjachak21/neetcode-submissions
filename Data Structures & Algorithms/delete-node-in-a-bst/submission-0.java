class Solution {

    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) {      //leaf node 
            return null;
        }

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        else {

            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            TreeNode successor = findMin(root.right); //inorder successor
            root.val = successor.val;
            root.right = deleteNode(root.right, successor.val);   //avoid dupicates

        }

        return root;
    }

    private TreeNode findMin(TreeNode root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;  //return smallest value in right subtree
    }
}



/* 31-dec-2026 | Happy New Year 2027 | May God bless me with New Good Job

Inorder Successor = The next node in Inorder traversal.
Why inorder successor?

In a BST:
- Left subtree contains smaller values.
- Right subtree contains larger values.
- The smallest value in the right subtree is the next greater value.
Therefore, replacing the deleted node with its inorder successor maintains the BST property.

*/



