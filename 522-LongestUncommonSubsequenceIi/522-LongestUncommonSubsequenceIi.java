// Last updated: 12/28/2026, 3:32:48 PM
class Solution {
    public int findLUSlength(String[] strs) {
        int n = strs.length;

        Arrays.sort(strs, (a,b)-> b.length()-a.length());

        for(int i=0; i<n; i++){
            boolean isUncommon = true;

            for(int j=0; j<n; j++){
                if(i==j) continue;

                if(isSubsequence(strs[i],strs[j])){
                    isUncommon = false;
                    break;
                }
            }

            if(isUncommon) return strs[i].length();
        }

        return -1;
    }

    public boolean isSubsequence(String s1, String s2){
        int i=0, j=0;

        while(i<s1.length() && j<s2.length()){
            if(s1.charAt(i)==s2.charAt(j)) i++;
            j++;
        }

        return i==s1.length();
    }
}