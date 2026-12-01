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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> ans= new ArrayList();
        List<Integer> list = new ArrayList();
        if(root == null){
            return ans;
        }
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            list = new ArrayList();
            for(int i=0;i<size;i++){
                TreeNode ele = queue.poll();
                list.add(ele.val);
                if(ele!=null && ele.left!=null){
                    queue.offer(ele.left);
                }
                if(ele!=null && ele.right!=null){
                    queue.offer(ele.right);
                }
            }
            ans.add(list);
        }
        return ans;
    }
}
