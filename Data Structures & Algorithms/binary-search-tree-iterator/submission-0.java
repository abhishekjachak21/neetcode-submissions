
class BSTIterator {

    Stack<TreeNode> stack = new Stack<>();

    public BSTIterator(TreeNode root) {
         while (root != null) {
            stack.push(root);
            root = root.left;
        }
    }
    
    public int next() {
        TreeNode node = stack.pop();
        TreeNode curr = node.right;

        while (curr != null) {
            stack.push(curr);
            curr = curr.left;
        }

        return node.val;
    }


    public boolean hasNext() {
        return !stack.isEmpty();
    }
}



/*
Expected usage:
BSTIterator iterator = new BSTIterator(root);

iterator.next();    // 3
iterator.next();    // 7
iterator.hasNext(); // true
iterator.next();    // 9
iterator.next();    // 15
iterator.next();    // 20
iterator.hasNext(); // false


Matlab iterator internally tree ko traverse karega, 
aur har next() call par ek element dega.
*/



/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */