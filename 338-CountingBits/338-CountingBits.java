// Last updated: 1/1/2027, 7:53:32 PM
class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];
        for(int i=0; i<=n; i++){
            int num = i;
            int c = 0;
            while(num>1){
                c += num&1;
                num = num>>1;
            }
            if(num==1) c++;
            ans[i] = c;
        }

        return ans;
    }
}