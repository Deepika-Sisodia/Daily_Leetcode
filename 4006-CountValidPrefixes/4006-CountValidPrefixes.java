// Last updated: 12/28/2026, 3:11:07 PM
class Solution {
    public int countValidPrefixes(String s) {
        int zero=0, one=0;
        int ans = 0;

        for(char c: s.toCharArray()){
            if(c=='0'){
                zero++;
            }
            else{
                one++;
            }

            if(Math.abs(zero-one)<=1){
                ans++;
            }
        }

        return ans;
    }
}