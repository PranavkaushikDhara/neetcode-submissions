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
    public boolean symmetric = true;
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return true;
        Queue<TreeNode> q = new ArrayDeque();
        q.offer(root);

        while(!q.isEmpty()){
            int size = q.size();
            ArrayList<TreeNode> list = new ArrayList();
            for(int i=0;i<size;i++){
                TreeNode curr = q.remove();
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
                list.add(curr.left);
                list.add(curr.right);
            }
            if(!isSymmetric(list)){
                symmetric = false;
                break;
            }

        }
        return symmetric;

    }

    public boolean isSymmetric(ArrayList<TreeNode> list){
        boolean symmetric = true;
        for(int i=0;i<list.size()/2;i++){
            TreeNode left = list.get(i);
            TreeNode right = list.get(list.size()-1-i);
            if(left == null && right == null){
                continue;
            }
            if(left == null || right == null){
                symmetric = false;
                break;
            }
            if(left.val!=right.val){
                    symmetric = false;
                    break;
            }

        }
        return symmetric;
    }
}
