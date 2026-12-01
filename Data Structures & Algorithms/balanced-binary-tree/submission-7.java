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
    public boolean balanced = true;
    public boolean isBalanced(TreeNode root) {
        if(root == null){
            return true;
        }
        assistant(root);
        return balanced;
    }

    public int assistant(TreeNode node){
        if(node == null){
            return 0;
        }
        int left = assistant(node.left);
        int right = assistant(node.right);
        if(Math.abs(left-right)>1){
            balanced = false;
        }
        return Math.max(left,right)+1;
    }
}
