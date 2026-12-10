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
    int result = 0;
    public int findBottomLeftValue(TreeNode root) {
        
        Queue<TreeNode> q = new ArrayDeque();
        q.offer(root);
        List<List<Integer>> al = new ArrayList();
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> temp = new ArrayList();
            for(int i=0;i<size;i++){
                TreeNode curr = q.remove();
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
                temp.add(curr.val);
            }
            al.add(temp);
        }
        return al.get(al.size()-1).get(0);
    }
}
