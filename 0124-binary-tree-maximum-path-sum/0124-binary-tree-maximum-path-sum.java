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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        helper(root);
        return max;
    }
    private int helper(TreeNode node) {
        if(node == null) return 0;

        if(node.left == null && node.right == null) {
            max = Math.max(max, node.val);
            return node.val;
        }

        int leftMax = Math.max(0, helper(node.left));
        int rightMax = Math.max(0, helper(node.right));
        max = Math.max(max, leftMax + rightMax + node.val);
        return Math.max(leftMax, rightMax) + node.val;
    }
}