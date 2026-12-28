// Last updated: 12/28/2026, 3:21:23 PM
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
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        
        int level = 0;

        while(!q.isEmpty()){
            int size = q.size();
            int prevVal = (level % 2 == 0) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            for(int i=0; i<size; i++){
                TreeNode node = q.poll();
                if(level%2==0){
                    if(node.val%2==0){
                        return false;
                    }
                    if(node.val<=prevVal){
                        return false;
                    }
                }

                else{
                    if(node.val%2!=0){
                        return false;
                    }
                    if(node.val>=prevVal){
                        return false;
                    }
                }

                prevVal = node.val;
                
                if(node.left!=null) q.add(node.left);
                if(node.right!=null) q.add(node.right);

            }
            
            
            level++;
        }

        return true;
    }
}