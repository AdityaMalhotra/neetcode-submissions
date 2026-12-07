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
        StringBuilder resultBuilder = new StringBuilder();
        helper(root,resultBuilder);
        return resultBuilder.toString();
    }

    private void helper(TreeNode root, StringBuilder serialized){
        if(root == null){
            serialized.append("n,");
            return;
        }
        
        serialized.append(root.val).append(",");

        helper(root.left,serialized);
        helper(root.right,serialized);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return build(tokens);
    }

    private TreeNode build(Queue<String> tokens){
        String token = tokens.poll();
        if(token.equalsIgnoreCase("n")){
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(token));

        node.left = build(tokens);
        node.right = build(tokens);

        return node;
    }
}
