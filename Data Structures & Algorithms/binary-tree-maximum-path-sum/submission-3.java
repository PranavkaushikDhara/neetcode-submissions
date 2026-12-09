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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return max;
    }

    public int dfs(TreeNode node){
        if(node == null){
            return 0;
        }
        int left =  dfs(node.left);
        int right = dfs(node.right);
        int current = Math.max(0,left)+Math.max(0,right)+node.val;
        max = Math.max(current,max);
        return Math.max(node.val,Math.max(left,right)+node.val);
    }
}
