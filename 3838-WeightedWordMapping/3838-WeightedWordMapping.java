// Last updated: 12/28/2026, 3:12:28 PM
class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb = new StringBuilder();

        for(String word : words){
            int sum = 0;
            for(int i=0; i<word.length(); i++){
                char ch = word.charAt(i);
                sum += weights[ch-'a'];
            }

            int rem = sum % 26;

            char map = (char) ('z'-rem);
            sb.append(map);
        }

        return sb.toString();
    }
}