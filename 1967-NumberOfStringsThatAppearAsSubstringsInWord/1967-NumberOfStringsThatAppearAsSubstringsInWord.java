// Last updated: 12/28/2026, 3:19:15 PM
class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int count = 0;

        for(String s : patterns){
            if(word.contains(s)){
                count++;
            }
        }

        return count;
    }
}