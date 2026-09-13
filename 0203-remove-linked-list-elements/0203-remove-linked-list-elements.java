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
    public ListNode removeElements(ListNode head, int val) {
        ListNode a=head;
        ListNode p=null;
        while(a!=null){
           if (a.val == val && p == null) {
                head = a.next;
                a = a.next;
            }
            else if (a.val == val) {
                p.next = a.next;
                a = a.next;
            }
            else {
                p = a;
                a = a.next;
            }

        }
        return head;
    }
}