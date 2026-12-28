// Last updated: 12/28/2026, 3:32:39 PM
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
    public int getMinimumDifference(TreeNode root) {
        List<Integer> ll = new ArrayList<>();
        inorder(root, ll);

        int min = Integer.MAX_VALUE;
        for(int i=1; i<ll.size(); i++){
            min = Math.min(min, Math.abs(ll.get(i)-ll.get(i-1)));
        }

        return min;
    }

    public void inorder(TreeNode root, List<Integer> ll){
        if(root==null){
            return;
        }

        inorder(root.left, ll);
        ll.add(root.val);
        inorder(root.right, ll);
    }
}