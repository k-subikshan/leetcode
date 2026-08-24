class Solution {

    List<String> a = new ArrayList<>();

    public List<String> binaryTreePaths(TreeNode root) {
        if (root == null) {
            return a;
        }

        dfs(root, "");
        return a;
    }

    public void dfs(TreeNode root, String s) {

        if (root == null) {
            return;
        }

        if (s.equals("")) {
            s = s + root.val;
        } else {
            s = s + "->" + root.val;
        }

        // Leaf node
        if (root.left == null && root.right == null) {
            a.add(s);
            return;
        }

        dfs(root.left, s);
        dfs(root.right, s);
    }
}