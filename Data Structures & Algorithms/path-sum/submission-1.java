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
    public boolean result = false;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        dfs(root,targetSum,0);
        return result;
    }

    public void dfs(TreeNode node, int target, int sum){
        if(node==null){
            return;
        }
        if(node.left == null && node.right == null){
            if(sum+node.val==target){
                result = true;
                return;
            }
        }
        dfs(node.left,target,sum+node.val);
        if(result == true){
            return;
        }
        dfs(node.right,target,sum+node.val);
    } 
}