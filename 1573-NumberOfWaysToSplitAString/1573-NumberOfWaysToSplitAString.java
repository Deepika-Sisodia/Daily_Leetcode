// Last updated: 12/28/2026, 3:21:31 PM
class Solution {
    public int numWays(String s) {
        final long MOD = 1_000_000_007L;
        int n = s.length();
        int c = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='1'){
                c++;
            }
        }
        if(c%3!=0){
            return 0;
        }

        if(c==0){
            long ways = (long) (n-1)*(n-2)/2;
            return (int) (ways%MOD);
        }

        int k = c/3; 
        int countOnes = 0;
        int z1=0, z2=0;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='1'){
                countOnes++;
            }
            else{
                if(countOnes==k){
                    z1++;
                }
                else if(countOnes==2*k){
                    z2++;
                }
            }
        }

        return (int) (((long)(z1+1)*(z2+1))%MOD);
    }
}