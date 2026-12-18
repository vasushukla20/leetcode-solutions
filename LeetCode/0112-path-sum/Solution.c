bool find(struct TreeNode* root, int targetSum, int sum) {
    if (root == NULL) {
        return false;
    }
    sum += root->val;
    if (root->left == NULL && root->right == NULL) {
        return sum == targetSum;
    }

    return find(root->left, targetSum, sum) ||
           find(root->right, targetSum, sum);
}

bool hasPathSum(struct TreeNode* root, int targetSum) {
    int sum = 0;
    return find(root, targetSum, sum);
}