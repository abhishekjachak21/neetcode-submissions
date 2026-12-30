class Solution {

    public boolean isValidBST(TreeNode root) {

        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {

        if (node == null) {
            return true;
        }

        if (node.val <= min || node.val >= max) {   //BST mei boundaries exclusive hoti h
            return false;
        }

        boolean left = validate(node.left, min, node.val); //boolean likha h Boolean ni

        boolean right = validate(node.right, node.val, max);

        return left && right;
    }
}


/* 30-dec-2026
Why long instead of int?
LeetCode constraints mein node values Integer.MIN_VALUE se Integer.MAX_VALUE tak ho sakti hain.
Isliye boundaries ke liye long use karna safe hai.

- Time: O(N) — Every node visited once.
- Space: O(H) — Recursive stack.

Empty tree bhi technically valid BST hota hai.
Kyunki usmein koi node hi nahi hai jo BST rules violate kare.
Isi wajah se NULL ke liye true return karte hain.
*/