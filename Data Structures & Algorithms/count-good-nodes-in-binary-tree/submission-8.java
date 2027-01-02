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
    public int goodNodes(TreeNode root) {
        return traverse(root, Integer.MIN_VALUE);
    }

    private int traverse(TreeNode root, Integer maxSoFar) {
        if (root == null) {
            return 0;
        }
        int counter = 0;
        if (root.val >= maxSoFar) {
            counter = 1;
        }
        int newMax = Math.max(maxSoFar, root.val);
        counter += traverse(root.left, newMax);
        counter += traverse(root.right, newMax);

        return counter;
    }
}
