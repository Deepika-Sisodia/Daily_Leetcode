// Last updated: 1/1/2027, 8:00:24 PM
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();

        if(root==null) return ans;
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean ltr = true;

        while(!q.isEmpty()){
            int size = q.size();
            LinkedList<Integer> ll = new LinkedList<>();

            for(int i=0; i<size; i++){
                TreeNode curr = q.poll();

                if(ltr) ll.addLast(curr.val);
                else ll.addFirst(curr.val);

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }

            ans.add(ll);

            ltr = !ltr;
        }

        return ans;
    }
}