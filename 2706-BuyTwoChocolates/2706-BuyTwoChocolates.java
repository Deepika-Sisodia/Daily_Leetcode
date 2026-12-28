// Last updated: 12/28/2026, 3:16:24 PM
class Solution {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int total = prices[0]+prices[1];
        if(money>=total){
            return money-total;
        }
        return money;
    }
}