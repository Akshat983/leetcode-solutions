
class Solution {
    public void flatten(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        preorder(q, root);

        while(!q.isEmpty()) {
            TreeNode temp = q.poll();
            temp.left = null;
            
            if(!q.isEmpty()) {
                temp.right = q.peek();
            }
        }
    }

    private void preorder(Queue<TreeNode> q, TreeNode root) {
        if(root == null) return;

        q.add(root);
        preorder(q, root.left);
        preorder(q, root.right);
    }
}
