// Last updated: 12/28/2026, 3:12:15 PM
class Solution {
    public String trimTrailingVowels(String s) {
        int i = s.length()-1;
        while(i>=0 && isVowel(s.charAt(i))){
            i--;
        }

        return s.substring(0,i+1);
    }

    public boolean isVowel(char ch){
        if(ch=='a' || ch=='i' || ch=='e' || ch=='o' || ch=='u'){
            return true;
        }
        return false;
    }
}