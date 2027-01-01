// Last updated: 1/1/2027, 7:54:33 PM
class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr = s.split(" ");
        if(arr.length!=pattern.length()) return false;

        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();

        for(int i=0; i<pattern.length(); i++){
            char ch = pattern.charAt(i);
            String st = arr[i];

            if(map1.containsKey(ch)){
                if(!map1.get(ch).equals(st)){
                    return false;
                }
            }
            else{
                map1.put(ch,st);
            }

            if(map2.containsKey(st)){
                if(map2.get(st)!=ch){
                    return false;
                }
            }
            else{
                map2.put(st,ch);
            }
        }

        return true;
    }
}