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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length == 0 || inorder.length == 0){
            return null;
        }

        TreeNode root = new TreeNode(preorder[0]);
        int location = fetchIndex(inorder,root.val);

        root.left = buildTree(Arrays.copyOfRange(preorder,1,location+1),
                                Arrays.copyOfRange(inorder,0,location));
        root.right = buildTree(Arrays.copyOfRange(preorder,location+1,preorder.length),
                                Arrays.copyOfRange(inorder,location+1,inorder.length));
        return root;
    }

    private int fetchIndex(int[] inorder,int val){
        for(int i=0;i<inorder.length;i++){
            if(inorder[i] == val){
                return i;
            }
        }
        return -1;
    }
}
