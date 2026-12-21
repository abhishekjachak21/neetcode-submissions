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
class Solution {
    
    public int maxDepth(TreeNode root) {

    if (root == null) {
        return 0;
    }

    int leftDepth = maxDepth(root.left);
    int rightDepth = maxDepth(root.right);

    return 1 + Math.max(leftDepth, rightDepth);
  }
}

/* solved on 21-dec-2026

//harr leaf, root h
//har root, leaf h.

Isko aise samjho:
- Har node apne recursive function call mein ek root ki tarah behave karta hai.
- Leaf node bhi apne subtree ka root hota hai.
- Lekin har root leaf nahi hota.
- Leaf node woh hota hai jiske left aur right dono children null hote hain.

//1 + for current root node depth.

*/