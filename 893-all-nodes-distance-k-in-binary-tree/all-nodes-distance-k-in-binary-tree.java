/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    void buildGraph(Map<TreeNode,TreeNode>map,TreeNode root){
        if(root==null)
            return;
        if(root.left!=null){
            map.put(root.left,root);
            buildGraph(map,root.left);
        }
        if(root.right!=null){
            map.put(root.right,root);
            buildGraph(map,root.right);
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode>map=new HashMap<>();
        buildGraph(map,root);
        Queue<TreeNode>q=new ArrayDeque<>();
        Set<Integer>visited=new HashSet<>();
        q.offer(target);
        visited.add(target.val);
        int dist=0;
        List<Integer>res=new ArrayList<>();
        while(dist!=k){
            int s=q.size();
            dist++;
            for(int i=0;i<s;i++){
                TreeNode x=q.poll();
                if(x.left!=null && !visited.contains(x.left.val)){
                    q.offer(x.left);
                    visited.add(x.left.val);
                }
                if(x.right!=null && !visited.contains(x.right.val)){
                    q.offer(x.right);
                    visited.add(x.right.val);
                }
                if(map.getOrDefault(x,null)!=null && !visited.contains(map.get(x).val)){
                    q.offer(map.get(x));
                    visited.add(map.get(x).val);
                }
            }
        }
        while(!q.isEmpty()){
            res.add(q.poll().val);
        }
        return res;
    }
}