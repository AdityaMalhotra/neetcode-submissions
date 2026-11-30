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
        if(preorder.length==0 || inorder.length==0){
            return null;
        }
        int val = preorder[0];
        TreeNode node = new TreeNode(val);
        int mid = getIndex(inorder,val);
        node.left = buildTree(Arrays.copyOfRange(preorder,1,mid+1),Arrays.copyOfRange(inorder,0,mid));
        node.right = buildTree(Arrays.copyOfRange(preorder, mid+1,preorder.length),Arrays.copyOfRange(inorder,mid+1,inorder.length));

        return node;
    }

    private int getIndex(int[] arr, int val){
        for(int i=0;i<arr.length;i++){
            if(arr[i] == val){
                return i;
            }
        }
        return -1;
    }
}
