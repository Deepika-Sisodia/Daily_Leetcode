// Last updated: 12/28/2026, 3:24:34 PM
class Solution {
    public int minCostToMoveChips(int[] position) {
        int even = 0;
        int odd = 0;

        for(int i : position){
            if(i%2==0){
                even++;
            }
            else{
                odd++;
            }
        }

        return Math.min(even, odd);
    }
}