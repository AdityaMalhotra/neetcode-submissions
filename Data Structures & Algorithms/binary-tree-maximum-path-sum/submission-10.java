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

    int maxPathSum = Integer.MIN_VALUE;
    
    public int maxPathSum(TreeNode root) {
        getSum(root);
        return maxPathSum;
    }

    private int getSum(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftPossible = getSum(root.left);
        int rightPossible = getSum(root.right);

        maxPathSum = Math.max(maxPathSum,root.val+leftPossible+rightPossible);

        int totalMax = Math.max(leftPossible + root.val,rightPossible + root.val);

        if(totalMax>0){
            return totalMax;
        }
        return 0;
    }
}
