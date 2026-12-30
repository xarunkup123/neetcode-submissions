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
    private int dia;
    public int diameterOfBinaryTree(TreeNode root) {
        dia=0;
        findHeight(root);
        return dia;
    }
    private int findHeight(TreeNode root){
        if(root==null){
            return 0;
        }
        int lh = findHeight(root.left);
        int rh = findHeight(root.right);
        dia=Math.max(dia,lh+rh);
        return 1+Math.max(lh,rh);
    }
}
