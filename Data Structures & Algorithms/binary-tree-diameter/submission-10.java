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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] result = new int[1];
        depthFirstSearch(root, result);
        return result[0]; 
    }

    private int depthFirstSearch(TreeNode root, int[] result) {
        if (root == null) {
            return 0;
        }
        int leftHeight = depthFirstSearch(root.left, result);
        int rightHeight = depthFirstSearch(root.right, result);
        result[0] = Math.max(result[0], leftHeight + rightHeight);
        return 1 + Math.max(leftHeight, rightHeight);

    }
}
