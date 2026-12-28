// Last updated: 12/28/2026, 3:30:16 PM
class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);
       
        HashSet<String> set = new HashSet<>();

        String ans = "";
        set.add(ans);

        for(String i : words){
            String s = i.substring(0,i.length()-1);
            if(set.contains(s)){
                set.add(i);

                if(i.length()>ans.length()){
                    ans = i;
                }
            }
        }

        return ans;
    }
}