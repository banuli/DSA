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

    public void inOrdT(TreeNode root){
        if(root == null) return;

        inOrdT(root.left);
        result.add(root.val);
        inOrdT(root.right);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        
        inOrdT(root);

        return result;
    }
}