class Solution {

    int diameter = 0; //final dia ek hi chhaiye, but heights multiple, so dia is global

    public int diameterOfBinaryTree(TreeNode root) {

        height(root);
        return diameter;
    }

    private int height(TreeNode root) {

        if (root == null) return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        diameter = Math.max(diameter, leftHeight + rightHeight);

        return 1 + Math.max(leftHeight, rightHeight);
    }
}

/* 29-dec-2026, today jannat felt.
past 4 days, i dont what was that ! it was diff, but forget it, and  continue work!

Diameter calculate karne ke liye left height + right height, but height return karne ke liye max(left, right) + 1.

Diameter: Dono directions use kar sakte hain.
Height: Parent ke liye sirf ek direction return kar sakte hain.

Diameter bhi har node par calculate hota hai, lekin humein un sabhi diameters mein se sirf maximum value chahiye.

*/