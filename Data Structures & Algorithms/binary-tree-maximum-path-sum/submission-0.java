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
    private int maxi;
    public int maxPathSum(TreeNode root) {
        maxi=Integer.MIN_VALUE;
        findHeight(root);
        return maxi;
    }
    private int findHeight(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftLL = Math.max(0, findHeight(root.left));
        int rightLL = Math.max(0,findHeight(root.right));
        maxi= Math.max(maxi, leftLL+rightLL+root.val);
        return root.val+Math.max(leftLL,rightLL);
    }
}
