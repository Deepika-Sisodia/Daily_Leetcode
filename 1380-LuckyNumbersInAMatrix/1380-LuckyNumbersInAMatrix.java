// Last updated: 12/28/2026, 3:22:44 PM
class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> ll = new ArrayList<>();
        for(int i=0; i<m; i++){
            int min = Integer.MAX_VALUE;
            int idx = 0;
            for(int j=0; j<n; j++){
                if(matrix[i][j]<min){
                    min = matrix[i][j];
                    idx = j;
                }
            }
            int max = Integer.MIN_VALUE;
            for(int j=0; j<m; j++){
                max = Math.max(max,matrix[j][idx]);
            }
            
            if(min==max){
                ll.add(min);
            }
        }

        
        
        return ll;
    }

}