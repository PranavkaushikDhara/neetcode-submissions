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
    int count = 0;
    public int goodNodes(TreeNode root) {
        goodNodes(root,Integer.MIN_VALUE);
        return count;
    }

    public void goodNodes(TreeNode node, int localMax){
        if(node == null){
            return;
        }
        if(localMax<=node.val){
            count++;
        }
        localMax = Math.max(localMax,node.val);
        goodNodes(node.left,localMax);
        goodNodes(node.right,localMax);
    }
}
