// Last updated: 12/28/2026, 3:24:26 PM
class Solution {
    public int minimumNumbers(int num, int k) {
        if(num==0) return 0;

        for(int i=1; i<=10 && i*k<=num; i++){
            if((num-i*k)>=0 && (num-i*k)%10==0){
                return i;
            }
        }
        return -1;
    }
}