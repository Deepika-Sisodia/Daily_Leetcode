// Last updated: 12/28/2026, 3:18:50 PM
class Solution {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        int n = security.length;
        int[] dec = new int[n];
        int[] inc = new int[n];

        for(int i=1; i<n; i++){
            if(security[i]<=security[i-1]){
                dec[i] = dec[i-1]+1;
            }
        }

        for(int i=n-2; i>=0; i--){
            if(security[i]<=security[i+1]){
                inc[i] = inc[i+1]+1;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(dec[i]>=time && inc[i]>=time){
                ans.add(i);
            }
        }

        return ans;
    }
}