// Last updated: 1/1/2027, 7:59:26 PM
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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        solve(root);
        return max;
    }

    public int solve(TreeNode root){
        if(root==null) return 0;

        int left = solve(root.left);
        int right = solve(root.right);

        left = Math.max(0, left);
        right = Math.max(0, right);

        int curr = root.val + left + right;

        max = Math.max(curr,max);

        return root.val + Math.max(left,right);
    }
}