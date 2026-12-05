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
    public int kthSmallest(TreeNode root, int k) {
        Queue<TreeNode> q = new LinkedList<>();
        inorder(q, root);
        int ans = 0;
        for(int i = 0; i < k; i++) {
            ans = q.peek().val;
            q.poll();
        }
        return ans;
    }
    private void inorder(Queue<TreeNode> q, TreeNode Node) {
        if(Node == null) return;
        inorder(q, Node.left);
        q.add(Node);
        inorder(q, Node.right);
    }
}