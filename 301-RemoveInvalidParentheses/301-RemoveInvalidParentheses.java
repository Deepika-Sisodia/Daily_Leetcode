// Last updated: 1/1/2027, 7:54:18 PM
class Solution {
    int maxLen = 0;
    public List<String> removeInvalidParentheses(String s) {
        int n = s.length();
        Set<String> set = new HashSet<>();

        solve(s,0,new StringBuilder(),0,set);

        

        return new ArrayList<>(set);
    }
    public void solve(String s, int i, StringBuilder curr, int count, Set<String> set){
        if(count<0) return;
        if(i==s.length()){
            if(count == 0){
                if(curr.length()>maxLen){
                    maxLen = curr.length();
                    set.clear();
                }
                if(curr.length()==maxLen){
                    set.add(curr.toString());
                }
            }

            return;
        }


        char ch = s.charAt(i);

        if(ch != '(' && ch != ')'){
            curr.append(ch);
            solve(s,i+1,curr,count,set);
            curr.deleteCharAt(curr.length()-1);

            return;
        }

        curr.append(ch);
        solve(s,i+1,curr,count+(ch=='(' ? 1 : -1),set);
        curr.deleteCharAt(curr.length()-1);
        solve(s,i+1,curr,count,set);

        return;
    }
}