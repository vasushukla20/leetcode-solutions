class Solution {
    public int deepestLeavesSum(TreeNode root) {
        int n = finddeep(root);
        return findsum(root, 1, n);
    }
    int finddeep(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(finddeep(root.left),
                            finddeep(root.right));
    }
    int findsum(TreeNode root, int depth, int n) {
        if (root == null) return 0;
        if (depth == n) return root.val;
        return findsum(root.left, depth + 1, n)
             + findsum(root.right, depth + 1, n);
    }
}