// Last updated: 12/28/2026, 3:31:08 PM
class Solution {
    static class Node{
        char ch;
        HashMap<Character, Node> child;
        boolean isTerminal;
        Node(char ch){
            this.ch=ch;
            child=new HashMap<>();
        }
    }
    public Solution() {
        root = new Node('*');
    }
    private static Node root;
    private static void insert(String word){
        Node curr=root;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(curr.child.containsKey(ch)){
                curr=curr.child.get(ch);
            }
            else{
                Node nn=new Node(ch);
                curr.child.put(ch,nn);
                curr=nn;
            }
        }
        curr.isTerminal=true;
    }
    private static String getRoot(String word){
        Node curr=root;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(!curr.child.containsKey(ch)){
                return word;
            }
            curr=curr.child.get(ch);
            ans.append(ch);
            if(curr.isTerminal){
                return ans.toString();
            }
        }
        return word;
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        for(String s:dictionary){
            insert(s);
        }
        StringBuilder sb=new StringBuilder();
        String arr[]=sentence.split(" ");
        for(int i=0;i<arr.length;i++){
            sb.append(getRoot(arr[i]));
            if(i<arr.length-1) sb.append(" ");
        }
        return sb.toString();
    }
}