// Last updated: 12/28/2026, 3:29:36 PM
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
    public TreeNode searchBST(TreeNode root, int val) {
        return search(root,val);
    }

    public TreeNode search(TreeNode root, int val){
        if(root == null){
            return null;
        }

        if(root.val == val){
            return root;
        }

        if(val<root.val){
            return search(root.left,val);
        }

        else{
            return search(root.right,val);
        }

    }
    
}