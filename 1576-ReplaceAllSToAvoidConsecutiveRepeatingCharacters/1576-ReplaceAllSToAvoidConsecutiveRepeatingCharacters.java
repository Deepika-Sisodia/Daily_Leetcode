// Last updated: 12/28/2026, 3:21:28 PM
class Solution {
    public String modifyString(String s) {
        if(s==null || s.isEmpty()){
            return "";
        }

        char[] chars = s.toCharArray();
        for(int i=0; i<chars.length; i++){
            if(chars[i] == '?'){
                for(char j='a'; j<='z'; j++){
                    chars[i]=j;
                    if(i>0 && chars[i-1] == j) continue;
                    if(i<chars.length-1 && chars[i+1] == j) continue;
                    break;
                }
            }
        }

        return new String(chars);
    }
}