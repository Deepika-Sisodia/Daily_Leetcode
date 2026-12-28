// Last updated: 12/28/2026, 3:19:47 PM
class Solution {
    public String largestOddNumber(String num) {
        if(num.charAt(num.length()-1) % 2 == 1){
            return num;
        }
        for(int i=num.length()-2; i>=0; i--){
            if(num.charAt(i)%2==1){
                return num.substring(0,i+1);
            }
        }
        return "";
    }
}