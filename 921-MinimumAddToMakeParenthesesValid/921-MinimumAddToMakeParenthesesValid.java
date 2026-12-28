// Last updated: 12/28/2026, 3:27:36 PM
class Solution {
    public int minAddToMakeValid(String s) {
        int count = 0;
        int n = s.length();
        Stack<Character> st = new Stack<>();

        for(int i=0; i<n; i++){
            if(s.charAt(i)=='('){
                st.push('(');
            }
            else{
                if(!st.isEmpty() && st.peek()=='('){
                    st.pop();
                }
                else{
                    st.push(')');
                } 
            }
        }

        return st.size();
    }
}