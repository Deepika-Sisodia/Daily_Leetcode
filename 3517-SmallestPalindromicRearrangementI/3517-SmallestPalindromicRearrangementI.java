// Last updated: 12/28/2026, 3:13:57 PM
class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        TreeMap<Character,Integer> map = new TreeMap<>();

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        StringBuilder left = new StringBuilder();
        char mid = ' ';
        boolean found = false;

        for(char c: map.keySet()){
            int len = map.get(c);
            for(int i=0; i<len/2; i++){
                left.append(c);
            }

            if(len%2==1){
                mid = c;
                found = true;
            }
        }

        StringBuilder right = new StringBuilder(left).reverse();

        if(found) left.append(mid);

        left.append(right);

        return left.toString();
    }
}