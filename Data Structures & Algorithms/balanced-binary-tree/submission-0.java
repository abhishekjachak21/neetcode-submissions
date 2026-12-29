class Solution {

    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;    //ret ke samne true wali condition likha kro.
    } 

    private int height(TreeNode node) {

        if (node == null) return 0;  // Base case: empty tree has height 0

        // Recursively get the height of the left subtree
        int leftHeight = height(node.left);
        if (leftHeight == -1) return -1;  // If the left subtree is unbalanced, return -1

        // Recursively get the height of the right subtree
        int rightHeight = height(node.right);
        if (rightHeight == -1) return -1;  // If the right subtree is unbalanced, return -1

        if (Math.abs(leftHeight - rightHeight) > 1) return -1;

        // Return the height of the current node
        return 1 + Math.max(leftHeight, rightHeight);
    }
}





//A tree is balanced when, at every node, the difference between left and right subtree heights is at most 1.

// Complexity:
// - Time: O(N)
// - Auxiliary space: O(H)