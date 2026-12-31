class Solution {

    int count = 0;
    int result = 0;

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    public void inorder(TreeNode root, int k) {

        if (root == null || count >= k) {
            return;
        }

        inorder(root.left, k);

        count++;    //jitna node traverse, utna count increase

        if (count == k) {
            result = root.val;
            return;
        }

        inorder(root.right, k);
    }
}


/*
Tree recursion mein agar tumhe kisi value ko multiple recursive calls ke across maintain karna hai, toh instance variable ya parameter passing use kar sakte ho.
*/