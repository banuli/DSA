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
    List<Integer> result = new ArrayList<>();
    
    public void PreOrdT(TreeNode root){
        if(root == null) return;

        result.add(root.val);
        PreOrdT(root.left);
        PreOrdT(root.right);
    }
    public List<Integer> preorderTraversal(TreeNode root) {

        PreOrdT(root);

        return result;   
    }
}