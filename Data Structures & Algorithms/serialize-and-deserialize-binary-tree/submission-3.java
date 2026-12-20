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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root,sb);
        return sb.toString();
    }

    private void serializeHelper(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("n,");
            return;
        }

        sb.append(root.val + ",");
        serializeHelper(root.left,sb);
        serializeHelper(root.right,sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque(Arrays.asList(data.split(",")));
        return deserializeHelper(tokens);
    }

    private TreeNode deserializeHelper(Queue<String> tokens){
        String token = tokens.poll();
        if(token.equals("n")){
            return null;
        }

        int val = Integer.parseInt(token);
        TreeNode node = new TreeNode(val);

        node.left = deserializeHelper(tokens);
        node.right = deserializeHelper(tokens);

        return node;
    }
}
