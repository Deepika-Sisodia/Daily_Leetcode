// Last updated: 1/1/2027, 7:51:33 PM
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        Stack<Integer> st3 = new Stack<>();

        while(l1!=null){
            st1.push(l1.val);
            l1 = l1.next;
        }

        while(l2!=null){
            st2.push(l2.val);
            l2 = l2.next;
        }
        int carry = 0;
        while(!st1.isEmpty() || !st2.isEmpty()){
            int sum = carry;
            if(!st1.isEmpty()) sum += st1.pop();
            if(!st2.isEmpty()) sum += st2.pop();
            carry = sum/10;
            st3.push(sum%10);
        }

        if(carry!=0){
            st3.push(carry);
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        while(!st3.isEmpty()){
            int value = st3.pop();
            temp.next = new ListNode(value);
            temp = temp.next;
        }

        return dummy.next;
    }
}