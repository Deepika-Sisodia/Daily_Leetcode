// Last updated: 12/28/2026, 3:31:12 PM
class Solution {
    Map<List<Integer>, Integer> dp = new HashMap<>();
    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        return solve(price, special, needs);
    }

    public int solve(List<Integer> price, List<List<Integer>> special, List<Integer> needs){
        if (dp.containsKey(needs)) {
            return dp.get(needs);
        }

        int n = price.size();

        int ans = 0;

        for(int i=0; i<n; i++){
            ans += price.get(i)*needs.get(i);
        }

        for(List<Integer> offer : special){
            List<Integer> left = new ArrayList<>();

            boolean canUse = true;

            for(int i=0; i<n; i++){
                int val = needs.get(i)-offer.get(i);

                if(val<0){
                    canUse = false;
                    break;
                }

                left.add(val);
            }

            if(canUse){
                int cost = offer.get(needs.size()) + solve(price, special,left);

                ans = Math.min(cost,ans);
            }
        }

        dp.put(needs, ans);


        return ans;
    }
}