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
    int maxPathSum = 0;
    public int maxPathSum(TreeNode root) {
        maxPathSum = root.val;
        dfs(root);

        return maxPathSum;
    }

    private int dfs(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftDfs = dfs(root.left);
        int rightDfs = dfs(root.right);

        maxPathSum = Math.max(maxPathSum,root.val + leftDfs+rightDfs);

        int currentPathSum = Math.max(root.val + leftDfs, root.val+rightDfs);

        if(currentPathSum > 0){
            return currentPathSum;
        }
        return 0;
    }
}
