// Last updated: 12/28/2026, 3:21:19 PM
class Solution {
    public int maxDepth(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int c = 0;
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch=='('){
                c++;
                max = Math.max(max,c);
            }
            else if(ch==')'){
                c--;
            }
        }

        if(max==Integer.MIN_VALUE) return 0;
        
        return max;
    }
}