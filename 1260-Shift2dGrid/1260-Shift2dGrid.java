// Last updated: 12/28/2026, 3:24:04 PM
class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int total = m*n;
        List<List<Integer>> ans = new ArrayList<>();
        k = k%(total);
        int[] arr = new int[m*n];
        int idx = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[idx] = grid[i][j];
                idx++;
            }
        }

        for(int i=0; i<m; i++){
            List<Integer> ll = new ArrayList<>();
            for(int j=0; j<n; j++){
                int newIdx = (i*n+j-k+total)%total;
                ll.add(arr[newIdx]);
            }
            ans.add(ll);
        }
        return ans;
        
    }
}