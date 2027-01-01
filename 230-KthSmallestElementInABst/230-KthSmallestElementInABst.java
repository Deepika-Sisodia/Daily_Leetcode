// Last updated: 1/1/2027, 7:55:42 PM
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
    int c = 0, ans = -1;
    public int kthSmallest(TreeNode root, int k) {
        func(root,k);
        return ans;
    }

    public void func(TreeNode root, int k){
        if(root==null){
            return;
        }

        func(root.left,k);
        c++;
        if(c==k){
            ans = root.val;
        }
        func(root.right,k);
    }
}