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
        serializeDfs(root,sb);
        String result = sb.toString();
        return result;
    }

    private void serializeDfs(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("n,");
            return;
        }

        sb.append(root.val).append(",");
        serializeDfs(root.left,sb);
        serializeDfs(root.right,sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return constructTree(tokens);
    }

    private TreeNode constructTree(Queue<String> tokens){
        if(tokens.isEmpty()){
            return null;
        }
        String val = tokens.poll();
        if(val.equals("n")){
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = constructTree(tokens);
        node.right = constructTree(tokens);

        return node;
    }
}
