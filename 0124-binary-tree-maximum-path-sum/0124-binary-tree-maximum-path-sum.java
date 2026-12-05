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
    public int maxPathSum(TreeNode root) {
        int sum[]=new int[1];
        sum[0]=Integer.MIN_VALUE;
        msum(root,sum);
        return sum[0];
    }
    int msum(TreeNode root,int max[]){
        if(root==null){
            return 0;
        }

        int lh=Math.max(0,msum(root.left, max));
        int rh =Math.max(0, msum(root.right,max));

        max[0]=Math.max(max[0],lh+rh+root.val);

        return Math.max(lh,rh)+root.val;
    }
}