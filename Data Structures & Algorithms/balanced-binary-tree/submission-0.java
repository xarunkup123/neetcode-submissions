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
    public boolean isBalanced(TreeNode root) {
        return defTree(root)!=-1;
    }
    private int defTree(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftLL = defTree(root.left);
        if(leftLL==-1)return -1;
        int rightLL = defTree(root.right);
        if(rightLL==-1)return -1;
        if(Math.abs(leftLL-rightLL)>1)return -1;
        return 1+Math.max(leftLL,rightLL);
    }
}
