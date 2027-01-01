// Last updated: 1/1/2027, 7:59:59 PM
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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ll = new ArrayList<>();

        func(root,targetSum,ans,ll);

        return ans;
    }

    public void func(TreeNode root, int target, List<List<Integer>> ans, List<Integer> ll){
        if(root == null){
            return;
        }

        ll.add(root.val);

        if(root.left == null && root.right == null && target == root.val){
            ans.add(new ArrayList<>(ll));
        }
    
        func(root.left, target-root.val, ans, ll);
        func(root.right, target-root.val, ans, ll);

        ll.remove(ll.size()-1);
    }
}