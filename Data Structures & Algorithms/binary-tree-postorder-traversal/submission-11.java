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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.right == null) {
                result.add(current.val);
                current = current.left;
            } else {
                TreeNode previous = current.right;
                while (previous.left != null && previous.left != current) {
                    previous = previous.left;
                }

                if (previous.left == null) {
                    result.add(current.val);
                    previous.left = current;
                    current = current.right;
                } else {
                    previous.left = null;
                    current = current.left;
                }
            }
        }
        Collections.reverse(result);
        return result;
    }
}