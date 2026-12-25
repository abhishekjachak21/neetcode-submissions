class Solution {

    Set<Integer> set = new HashSet<>();

    public boolean findTarget(TreeNode root, int k) {

        if (root == null) {
            return false;
        }

        int complement = k - root.val;

        if (set.contains(complement)) {
            return true;
        }

        set.add(root.val);

        boolean left = findTarget(root.left, k);

        if (left) {
            return true;
        }


        boolean right = findTarget(root.right, k);

        return right;
    }
}

/* done on 25-12-2026.

recursion in tree, is similar to grid dp recursion, 
in that, we used to add up + left ans
here we add left + right subtree ans.

- Agar data multiple recursive calls ke beech share karna hai → common object/state use karo.
- Agar data sirf current recursive call ke liye hai → local variable use karo.
*/