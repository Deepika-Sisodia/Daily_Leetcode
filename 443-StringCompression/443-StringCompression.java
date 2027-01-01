// Last updated: 1/1/2027, 7:51:35 PM
class Solution {
    public int compress(char[] chars) {
        int i = 0;
        int idx = 0;
        while(i<chars.length){
            char curr = chars[i];
            int count = 0;
            while(i<chars.length && curr == chars[i]){
                count++;
                i++;
            }
            chars[idx++] = curr;

            if(count>1){
                String num = Integer.toString(count);
                for(char ch: num.toCharArray()){
                    chars[idx++] = ch;
                }
            }
        }

        return idx;
    }
}