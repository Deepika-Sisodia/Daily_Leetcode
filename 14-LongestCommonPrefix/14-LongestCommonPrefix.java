// Last updated: 1/1/2027, 8:04:25 PM
class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        Arrays.sort(strs);

        String st = "";
        for(int i=0; i<strs[0].length(); i++){
            if(strs[0].charAt(i)!=strs[n-1].charAt(i)){
                return st;
            }

            st += strs[0].charAt(i);
        }
        return st;
    }
}