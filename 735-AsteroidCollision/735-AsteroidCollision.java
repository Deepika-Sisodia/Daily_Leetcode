// Last updated: 12/28/2026, 3:30:08 PM
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();

        for(int i : asteroids){
            boolean destroyed = false;
            while(!st.isEmpty() && i<0 && st.peek()>0){
                if(st.peek()==-i){
                    st.pop();
                    destroyed = true;
                    break;
                }
                else if(st.peek()>-i){
                    destroyed = true;
                    break;
                }
                else{
                    st.pop();
                }
            }

            if(!destroyed){
                st.push(i);
            }
        }

        int[] ans = new int[st.size()];
        int i = st.size()-1;
        while(!st.isEmpty()){
            ans[i] = st.pop(); 
            i--;
        }

        return ans;
    }
}