class Solution {

    public TreeNode insertIntoBST(TreeNode root, int val) {

        if (root == null) {
            return new TreeNode(val);
        }

        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } 
        else {
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }
}

/*
Important: The new node wasn't automatically attached to the tree when it was created. The assignment root.left = ... performs that connection.

root.left = insertIntoBST(null, 5);
root.left = new TreeNode(5);
*/