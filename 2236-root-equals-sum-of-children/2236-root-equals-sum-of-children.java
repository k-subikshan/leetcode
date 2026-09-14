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
    int sum=0;
    public boolean checkTree(TreeNode root) {
        child(root);
        return root.val==sum;
    }
    public void child(TreeNode root){
        if(root==null){
            return ;
        }
        else if(root.left==null&&root.right==null){
            sum+=root.val;
        }
        child(root.left);
        child(root.right);
    }
}