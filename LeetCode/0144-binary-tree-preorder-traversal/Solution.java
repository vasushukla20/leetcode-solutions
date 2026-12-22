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
    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> arr=new ArrayList<>();
        getn(root,arr);
        return arr;
    }
    void getn(TreeNode root,ArrayList<Integer> arr){
        if (root == null) return;
        arr.add(root.val);
        if (root.left != null) getn(root.left, arr);
        if (root.right != null) getn(root.right, arr);
    }
}