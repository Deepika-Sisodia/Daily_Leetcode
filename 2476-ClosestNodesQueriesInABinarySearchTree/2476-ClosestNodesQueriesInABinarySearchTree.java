// Last updated: 12/28/2026, 3:16:52 PM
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
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ll = new ArrayList<>();
        inorder(root,ll);

        for(int i=0; i<queries.size(); i++){
            ans.add(new ArrayList<>(search(ll,queries.get(i))));
        }

        return ans;
    }

    public void inorder(TreeNode root, List<Integer> ll){
        if(root==null){
            return;
        }
        inorder(root.left,ll);
        ll.add(root.val);
        inorder(root.right,ll);
    }

    public List<Integer> search(List<Integer> ll, int target){
        List<Integer> ans = new ArrayList<>();
        int lo = 0;
        int hi = ll.size()-1;
        int min = -1;
        int max = -1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;

            if(ll.get(mid)==target){
                min =  ll.get(mid);
                max = ll.get(mid);
                break;
            }
            else{
                if(ll.get(mid)>target){
                    max = ll.get(mid);
                    hi = mid-1;
                }
                else{
                    min = ll.get(mid);
                    lo = mid+1;
                }
            }
        }

        ans.add(min);
        ans.add(max);

        return ans;
    }
}