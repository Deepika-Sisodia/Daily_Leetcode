// Last updated: 12/28/2026, 3:16:01 PM
class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();

        String ans = "";
        int c = 0;
        int l = 0;


        for(int r=0; r<n; r++){
            
            if(s.charAt(r)=='1'){
                c++;
            }

            while(c>k){
                if(s.charAt(l)=='1'){
                    c--;
                }
                l++;
            }


            

            if(c==k){
                

                while(l<r && s.charAt(l)=='0'){
                    l++;
                }

                String curr = s.substring(l,r+1);

                if(ans.length()==0 || ans.length()>curr.length() || (curr.length()==ans.length() && curr.compareTo(ans)<0)){
                    ans = curr;
                }
                    
            } 
        }

        return ans;
    }
}