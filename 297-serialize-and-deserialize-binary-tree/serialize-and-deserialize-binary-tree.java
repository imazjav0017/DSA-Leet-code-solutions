/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        serializeHelper(root,sb);
        return sb.toString();
    }
    public void serializeHelper(TreeNode root,StringBuilder sb){
        if(root==null){
            sb.append("#,");
        }
        else{
            sb.append(root.val).append(",");
            serializeHelper(root.left,sb);
            serializeHelper(root.right,sb);
        }
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[]tokens=data.split(",");
        int[]index=new int[1];
        index[0]=0;
        TreeNode root= dfs(tokens,index);
        return root;
    }
    TreeNode dfs(String[]tokens,int[]index){
        String token=tokens[index[0]++];
        if(token.equals("#")){
            return null;
        }
        TreeNode root=new TreeNode(Integer.parseInt(token));
        root.left=dfs(tokens,index);
        root.right=dfs(tokens,index);
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));