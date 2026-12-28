// Last updated: 12/28/2026, 3:24:09 PM
class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>();
        boolean[] d = new boolean[n];

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(i);
            }
            else if(ch==')'){
                if(!st.isEmpty()){
                    st.pop();
                }
                else{
                    d[i] = true;
                }
            }
        }

        while(!st.isEmpty()){
            d[st.pop()] = true;
        }

        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++){
            if(!d[i]){
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}