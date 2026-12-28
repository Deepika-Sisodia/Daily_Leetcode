// Last updated: 12/28/2026, 3:19:45 PM
class Solution {
    public boolean sumGame(String num) {
        int n = num.length();

        int left = 0;
        int right = 0;

        int lq = 0;
        int rq = 0;

        for(int i=0; i<n/2; i++){
            char ch = num.charAt(i);
            if(ch!='?'){
                left += (ch-'0');
            }
            else{
                lq++;
            }
        }


        for(int i=n/2; i<n; i++){
            char ch = num.charAt(i);
            if(ch!='?'){
                right += (ch-'0');
            }
            else{
                rq++;
            }
        }

        if((lq+rq)%2==1){
            return true;
        }
        
        return left + 9*(lq/2) != right + 9*(rq/2);
    }
}