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

    int result = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        helper(root);

        return result;
    }

    private int helper(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftMaxPossible = helper(root.left);
        int rightMaxPossible = helper(root.right);

        int totalMax = Math.max(root.val + leftMaxPossible,root.val + rightMaxPossible);

        result = Math.max(result,root.val+leftMaxPossible+rightMaxPossible);

        return totalMax > 0 ? totalMax : 0;
    }
}
