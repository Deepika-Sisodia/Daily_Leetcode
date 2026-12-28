// Last updated: 12/28/2026, 3:28:37 PM
class Solution {
    public int scoreOfParentheses(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for(int i=0; i<n; i++){
            if(s.charAt(i)=='('){
                st.push(0);
            }
            else{
                int val = st.pop();
                int score = (val==0) ? 1 : (2*val);
                st.push(score + st.pop());
            }
        }

        return st.pop();
    }
}