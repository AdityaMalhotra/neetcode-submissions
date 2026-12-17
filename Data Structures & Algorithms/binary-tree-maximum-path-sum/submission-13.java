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

    int maxPossible = 0;

    public int maxPathSum(TreeNode root) {
        maxPossible = root.val;
        dfs(root);
        return maxPossible;
    }

    private int dfs(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftPossible = dfs(root.left);
        int rightPossible = dfs(root.right);

        maxPossible = Math.max(maxPossible,root.val+leftPossible+rightPossible);

        int returnPossible = Math.max(root.val + leftPossible,root.val+rightPossible);

        return returnPossible > 0? returnPossible : 0;
    }
}
