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

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        getSum(root);
        return maxSum;
    }

    private int getSum(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftSum = getSum(root.left);
        int rightSum = getSum(root.right);

        int totalMax = Math.max(leftSum+root.val,rightSum+root.val);

        maxSum = Math.max(maxSum,leftSum+rightSum+root.val);

        return totalMax>0?totalMax : 0;
    }
}
