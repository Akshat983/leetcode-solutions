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
    public int sumNumbers(TreeNode root) {
        if(root == null) return 0;
        return helper(root, 0);
    }
    private int helper(TreeNode node, int cur) {
        if(node == null) return 0;
        if(node.left == null && node.right == null) return cur*10 + node.val;;
        int left = helper(node.left, cur*10 + node.val);
        int right = helper(node.right, cur*10 + node.val);
        return left + right;
    }
}