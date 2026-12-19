import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();//created list
        ArrayList<String> path = new ArrayList<>();
        findPath(root, path, result);
        return result;
    }

    private void findPath(
            TreeNode node,
            ArrayList<String> path,
            List<String> result
    ) {
        if (node == null) {
            return;
        }

        path.add(String.valueOf(node.val));

        if (node.left == null && node.right == null) {//if end node then
            result.add(String.join("->", path));
        } else {
            findPath(node.left, path, result);
            findPath(node.right, path, result);
        }

        path.remove(path.size() - 1);//it will remove the path and make it empty
    }
}