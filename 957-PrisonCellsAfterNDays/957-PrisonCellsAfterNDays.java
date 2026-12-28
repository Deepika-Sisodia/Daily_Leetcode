// Last updated: 12/28/2026, 3:27:08 PM
class Solution {
    public int[] prisonAfterNDays(int[] cells, int n) {
        n = n % 14;
        if (n == 0) n = 14;

        for(int i=0; i<n; i++){
            int[] ans = new int[cells.length];
            ans[0] = ans[cells.length-1] = 0;

            for(int j=1; j<cells.length-1; j++){
                if(cells[j-1]==cells[j+1]){
                    ans[j] = 1;
                }
                else{
                    ans[j] = 0;
                }
            }

            cells = ans;
        }

        return cells;
    }
}