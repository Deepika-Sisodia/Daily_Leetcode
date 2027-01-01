// Last updated: 1/1/2027, 8:03:43 PM
class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1){
            return Integer.MAX_VALUE;
        }

        long dvd =  Math.abs((long) dividend);
        long dvs =  Math.abs((long) divisor);

        int res = 0;
        while(dvd>=dvs){
            long temp = dvs;
            int mul = 1;
            while(dvd >= (temp<<1)){
                temp <<= 1;
                mul <<= 1;
            }
            res += mul;
            dvd -= temp;
        }

        if((dividend<0) ^ (divisor<0)){
            res = -res;
        }

        return res;
    }
}