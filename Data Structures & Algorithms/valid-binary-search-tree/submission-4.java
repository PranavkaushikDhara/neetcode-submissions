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
    public boolean isValid = true;
    public boolean isValidBST(TreeNode root) {
        if(root == null){
            return true;
        }
        isValidBSTHelper(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
        return isValid;
    }

    public void isValidBSTHelper(TreeNode node, int min, int max) {
        if(node == null){
            return;
        }
        if(node.val<=min|| node.val>=max){
            isValid = false;
        }
        isValidBSTHelper(node.left,min,node.val);
        isValidBSTHelper(node.right,node.val,max);
    }
}
