class Solution {

    public int goodNodes(TreeNode root) {

        return countGoodNodes(root, Integer.MIN_VALUE);
        
    }

    private int countGoodNodes(TreeNode root, int maxSoFar) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.val >= maxSoFar) {
            count++;
        }

        int newMax = Math.max(maxSoFar, root.val);

        int left = countGoodNodes(root.left, newMax);
        int right = countGoodNodes(root.right, newMax);

        return count + left + right;
   }
}

/* 31-dec-2026, 2.39pm, hope this is the last problem of the year

Doubt -> left subtree ka newMax right ko jata h? kyu?

Left branch ka maximum right branch ko affect nahi karta.

Technically, Java mein int primitive value pass hoti hai. Left recursive call apne local newMax calculations karta hai. Parent ka newMax change nahi hota.

Both calls receive the parent's newMax, 
not the maximum calculated inside the other subtree.

*/
