// Last updated: 12/28/2026, 3:18:25 PM
class Solution {
    public int minimumCost(int[] cost) {
        int n = cost.length;
        Arrays.sort(cost);

        int ans = 0;
        int count = 0;
        for(int i=n-1; i>=0; i--){
            count++;
            if(count%3==0) continue;
            ans += cost[i];
        }

        return ans;
    }
}