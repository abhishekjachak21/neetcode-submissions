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

class Solution{
public List<List<Integer>> levelOrder(TreeNode root) {

    // 1. Store final answer
    List<List<Integer>> result = new ArrayList<>();

    // 2. Handle empty tree
    if (root == null) {
        return result;
    }

    // 3. Create Queue and insert root
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    // 4. Process until Queue becomes empty
    while (!queue.isEmpty()) {

        // Number of nodes at current level
        int size = queue.size();

        // Store current level's values
        List<Integer> level = new ArrayList<>();

        // Process only current level's nodes
        for (int i = 0; i < size; i++) {

            TreeNode node = queue.poll();

            // Add current node's value
            level.add(node.val);

            // Add children for next level
            if (node.left != null) {
                queue.offer(node.left);
            }

            if (node.right != null) {
                queue.offer(node.right);
            }
        }

        // Add completed level to result
        result.add(level);
    }

    return result;
}
}

/*

- amazing algo. try on 18-12-2026.

- queue stores TreeNode objects, not integer values, because we need access to their left and right children.
- level stores Integer values because that's what the problem asks us to return.

*/