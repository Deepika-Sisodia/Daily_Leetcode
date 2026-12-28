// Last updated: 12/28/2026, 3:18:51 PM
class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int ans = 0;

        for(int i=0; i<n; i++){
            if(colors[i] != colors[0]){
                ans = Math.max(ans,i);
            }
            if(colors[i] != colors[n-1]){
                ans = Math.max(ans,n-1-i);
            }
        }

        

        return ans;
    }
}