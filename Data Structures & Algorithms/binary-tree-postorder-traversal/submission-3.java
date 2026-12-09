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
    List<Integer> list = new ArrayList();
    public List<Integer> postorderTraversal(TreeNode root) {
        if(root == null){
            return list;
        }
        dfs(root);
        return list;
    }

    public void dfs(TreeNode node) {
        if(node == null){
            return;
        }
        // if(node.left == null && node.right == null){
        //     list.add(node.val);
        // }
        dfs(node.left);
        dfs(node.right);
        list.add(node.val);

    }

}