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
    public boolean isSameTree(TreeNode first, TreeNode second) {
        Stack<TreeNode> firstStack = new Stack<>();
        Stack<TreeNode> seconStack = new Stack<>();
        
        firstStack.push(first);
        seconStack.push(second);

        while (!firstStack.isEmpty() && !seconStack.isEmpty()) {
            TreeNode firstNode = firstStack.pop();
            TreeNode secondNode = seconStack.pop();
            if (firstNode == null && secondNode == null) {
               continue;
            }
            if (firstNode == null || secondNode == null || firstNode.val != secondNode.val) {
                return false;
            }
            firstStack.push(firstNode.left);
            firstStack.push(firstNode.right);
            seconStack.push(secondNode.left);
            seconStack.push(secondNode.right);
        }
        return true;
    }
}
