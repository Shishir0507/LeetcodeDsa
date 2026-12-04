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
        int a=isCheck(root);
        if(a==-1){
            return false;
        }
        return true;
    }
    int isCheck(TreeNode root){
        if(root==null){
            return 0;
        }
        int lh=0;
        int rh =0;
        lh=isCheck(root.left);
         if(lh==-1 ){
            return -1;
        }
        rh=isCheck(root.right);
        if( rh==-1){
            return -1;
        }
        if(Math.abs(lh-rh)>1){
            return -1;
        }

        return Math.max(lh,rh)+1;
    }
}