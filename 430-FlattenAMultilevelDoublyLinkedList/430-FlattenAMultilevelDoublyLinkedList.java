// Last updated: 12/28/2026, 3:29:40 PM
/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head == null) return head;

        Node temp = head;
        Stack<Node> st  = new Stack<>();

        while(temp!=null){
            if(temp.child!=null){

                if(temp.next!=null){
                    st.push(temp.next);
                }

                temp.next = temp.child;
                temp.child.prev = temp;
                temp.child = null;
            }

            if(temp.next==null && !st.isEmpty()){
                temp.next = st.pop();
                temp.next.prev = temp;
            }

            temp = temp.next;
        }

        return head;
    }
}