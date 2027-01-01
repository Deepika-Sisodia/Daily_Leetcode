// Last updated: 1/1/2027, 8:01:35 PM
class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();

        int start = -1;
        int ans = Integer.MAX_VALUE;
        int c = 0;

        int l = 0;

        Map<Character, Integer> map = new HashMap<>();

        for(int r=0; r<m; r++){
            char ch = t.charAt(r);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        for(int r=0; r<n; r++){
            char cr = s.charAt(r);
            if(map.containsKey(cr)){
                if(map.get(cr)>0){
                    c++;
                }
                map.put(cr, map.get(cr)-1);
            }

            while(c==m){
                if(r-l+1<ans){
                    ans = r-l+1;
                    start = l;
                }

                char cl = s.charAt(l);
                if(map.containsKey(cl)){
                    map.put(cl, map.get(cl)+1);
                    if(map.get(cl)>0){
                        c--;
                    }
                }
                l++;
            }
        }

        if(start == -1) return "";

        return s.substring(start, start+ans);
    }
}