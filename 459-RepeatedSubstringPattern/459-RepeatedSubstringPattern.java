// Last updated: 1/1/2027, 7:51:00 PM
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();

        for(int len=1; len<=n/2; len++){
            if(n%len==0){
                String sub = s.substring(0,len);
                StringBuilder sb = new StringBuilder();

                int times = n/len;
                for(int j=0; j<times; j++){
                    sb.append(sub);
                }

                if(sb.toString().equals(s)) return true;
            }
        }

        return false;
    }
}