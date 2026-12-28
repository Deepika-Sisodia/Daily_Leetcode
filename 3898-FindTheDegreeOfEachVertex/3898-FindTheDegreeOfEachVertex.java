// Last updated: 12/28/2026, 3:11:45 PM
class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        
        int[] res = new int[n];
        
        for(int i=0; i<n; i++){
            int deg = 0;
            for(int j=0; j<n; j++){
                if(matrix[i][j] == 1){
                    deg++;
                }
            }
            res[i] = deg;
        }

        return res;
    }
}