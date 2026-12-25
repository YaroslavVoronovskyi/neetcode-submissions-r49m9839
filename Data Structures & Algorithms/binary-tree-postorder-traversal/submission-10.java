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
        Stack<Boolean> visited = new Stack<>();
        Stack<TreeNode> stack = new Stack<>();

        stack.push(root);
        visited.push(false);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            boolean visit = visited.pop();

            if (current != null) {
                if (visit) {
                    result.add(current.val);
                } else {
                    stack.push(current);
                    visited.push(true);
                    stack.push(current.right);
                    visited.push(false);
                    stack.push(current.left);
                    visited.push(false);
                }
            }
        }
        return result;
    }
}