// Last updated: 12/28/2026, 3:13:09 PM
class Solution {
    public int gcdOfOddEvenSums(int n) {
        long sumOdd = 0;
        long sumEven = 0;
        for(int i=1; i<2*n; i++){
            if(i%2 == 1){
                sumOdd+=i;
            }
            else{
                sumEven+=i;
            }
        }

        return (int) gcd(sumOdd,sumEven);
    }

    public long gcd(long a, long b){
        while(b!=0){
            long temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
}