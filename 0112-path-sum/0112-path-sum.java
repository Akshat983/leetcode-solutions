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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        return helper(root, targetSum);
    }

    private boolean helper(TreeNode node, int target) {
        if(node.left == null && node.right == null) {
            return target == node.val;
        }
        boolean left = false;
        boolean right = false;
        if(node.left != null) {
            left = helper(node.left, target - node.val);
        }
        if(node.right != null) {
            right = helper(node.right, target - node.val);
        }
        return left || right;
    }
}