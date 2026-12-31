class Solution {

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (root == null) return false;   //ye main tree mei search krra h. 
                                          //root nahi milne pe false return karega  
          
        if (isSameTree(root, subRoot)) return true;   

        return isSubtree(root.left, subRoot)
                || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        
       if(p==null && q==null) return true;
       if(p==null || q==null) return false;
       if(p.val != q.val) return false;
       
       boolean left = isSameTree(p.left, q.left);
       boolean right = isSameTree(p.right, q.right);
       
       return left && right;
    }

}



/*
- isSameTree() checks whether two trees are identical.
- isSubtree() searches for a matching subtree. If the search reaches null, the subtree wasn't found on that path.

When should I stop searching?
There are only two possibilities:
1. We found the subtree.
2. We have nowhere left to search.
*/