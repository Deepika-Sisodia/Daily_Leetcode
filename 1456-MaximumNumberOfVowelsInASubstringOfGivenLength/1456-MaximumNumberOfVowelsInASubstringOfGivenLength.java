// Last updated: 12/28/2026, 3:22:00 PM
class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int max = 0;
        int c = 0;
        
        int l=0, r=0;
        while(r<n){
            char ch = s.charAt(r);
            if(ch=='a' || ch=='i' || ch=='e' || ch=='o' || ch=='u'){
                c++;
            }

            if(r-l+1>k){
                char cl = s.charAt(l);
                if(cl=='a' || cl=='i' || cl=='e' || cl=='o' || cl=='u'){
                    c--;
                }
                l++;
            }

            max = Math.max(c,max);
            r++;
        }

        return max;
    }
}