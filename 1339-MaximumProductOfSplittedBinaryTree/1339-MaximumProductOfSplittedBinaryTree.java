// Last updated: 12/28/2026, 3:23:12 PM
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
    long maxProd = 0;
    long totalSum = 0;
    final long MOD = 1_000_000_007;
    public int maxProduct(TreeNode root) {
        // compute the total sum
        totalSum = getTotalSum(root);

        // dfs for maxProd
        dfs(root);

        return (int) (maxProd % MOD);

    }

    public long getTotalSum(TreeNode root){
        if(root==null) return 0;
        return root.val + getTotalSum(root.left) + getTotalSum(root.right);
    }

    public long dfs(TreeNode root){
        if(root==null) return 0;
        long left = dfs(root.left);
        long right = dfs(root.right);
        long subtreeSum = root.val + left + right;

        maxProd = Math.max(subtreeSum * (totalSum-subtreeSum), maxProd);
        
        return subtreeSum;
    }
}