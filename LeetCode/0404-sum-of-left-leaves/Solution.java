class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        return findsum(root);
    }

    int findsum(TreeNode root) {
        if (root == null) return 0;

        int sum = 0;

        if (root.left != null &&
            root.left.left == null &&
            root.left.right == null) {

            sum += root.left.val;
        }

        sum += findsum(root.left);
        sum += findsum(root.right);

        return sum;
    }
}