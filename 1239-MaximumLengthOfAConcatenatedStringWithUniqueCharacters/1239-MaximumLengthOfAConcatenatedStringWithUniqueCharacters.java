// Last updated: 12/28/2026, 3:24:21 PM
class Solution {
    Map<String, Integer> map;
    public int maxLength(List<String> arr) {
        int n = arr.size();

        map = new HashMap<>();
        map.clear();

        return solve(arr,n,0,"");
    }
    public int solve(List<String> arr,int n, int idx, String temp){
        if(idx>=n){
            return temp.length();
        }

        int inc = 0;
        int exc = 0;

        if(map.containsKey(temp)){
            return map.get(temp);
        }

        if(hasDuplicate(arr.get(idx),temp)){
            exc = solve(arr,n,idx+1,temp);
        }
        else{
            exc = solve(arr,n,idx+1,temp);
            inc = solve(arr,n,idx+1,temp + arr.get(idx));
        }

        int ans = Math.max(inc,exc);
        map.put(temp, ans);
        return ans;
    }

    public boolean hasDuplicate(String s1, String s2){
        int[] freq = new int[26];

        for(int i=0; i<s1.length(); i++){
            char ch = s1.charAt(i);
            if(freq[ch-'a']>0){
                return true;
            }
            freq[ch-'a']++;
        }

        for(int i=0; i<s2.length(); i++){
            char ch = s2.charAt(i);
            if(freq[ch-'a']>0){
                return true;
            }
        }

        return false;
    }
}