// Last updated: 12/28/2026, 3:15:08 PM
class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        List<Integer> ll = new ArrayList<>();
        
        int[] suffix = new int[n+1];

        int i=n-1, j=m-1;
        int matches = 0;
        while(i>=0){
            if(j>=0 && word1.charAt(i)==word2.charAt(j)){
                matches++;
                j--;
            }
            suffix[i] = matches;
            i--;
        }

        i=0;
        j=0;

        boolean canChange = true;
        while(i<n && j<m){
            if(word1.charAt(i) == word2.charAt(j)){
                ll.add(i);
                j++;
            }
            else if(canChange && suffix[i+1]>=m-j-1){
                ll.add(i);
                canChange = false;
                j++;
            }
            i++;
        }

        if (ll.size() != m) {
            return new int[]{};
        }


        int[] ans = new int[ll.size()];

        for(int k=0; k<ll.size(); k++){
            ans[k] = ll.get(k);
        }

        

        return ans;
    }
}