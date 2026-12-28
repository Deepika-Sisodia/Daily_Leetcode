// Last updated: 12/28/2026, 3:20:09 PM
class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
            return edges[0][0];
        }

        return edges[0][1];
    }
}