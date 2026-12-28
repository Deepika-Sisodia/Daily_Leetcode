// Last updated: 12/28/2026, 3:22:17 PM
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        int max = 0;

        for(int i : candies){
            if(i>max){
                max = i;
            }
        }

        List<Boolean> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(candies[i]+extraCandies >= max){
                ans.add(true);
            }
            else{
                ans.add(false);
            }
        }

        return ans;
    }
}