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
    ListNode a=new ListNode();
    ListNode a1=new ListNode();
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null){
            return list2;
        }
        else if(list2==null){
            return list1;
        }
        else if(list2==null&&list1==null){
            return list2;
        }
        else{
            a1=a;
            list(list1,list2,0);
            return a1;
        } 
    }
    public void list(ListNode list1,ListNode list2,int n) {
        if(list1==null&&list2==null){
            return;
        }
        else if(list1==null){
            ListNode a2=new ListNode();
                a2.val=list2.val;
                a.next=a2;
                a=a.next;
                list2=list2.next;
        }
        else if(list2==null){
            ListNode a2=new ListNode();
                a2.val=list1.val;
                a.next=a2;
                a=a.next;
                list1=list1.next;
        }
        else{
            if(list1.val<list2.val){
            if(n==0){
                a.val=list1.val;
                n++;
                list1=list1.next;
            }
            else{
                ListNode a2=new ListNode();
                a2.val=list1.val;
                a.next=a2;
                a=a.next;
                list1=list1.next;
            }}
            else if(list1.val>list2.val){
            if(n==0){
                a.val=list2.val;
                n++;
                list2=list2.next;
            }
            else{
                ListNode a2=new ListNode();
                a2.val=list2.val;
                a.next=a2;
                a=a.next;
                list2=list2.next;
            }}
            else{
                if(n==0){
                a.val=list2.val;
                n++;
                list2=list2.next;
                ListNode a2=new ListNode();
                a2.val=list1.val;
                a.next=a2;
                a=a.next;
                list1=list1.next;
            }
            else{
                ListNode a2=new ListNode();
                a2.val=list2.val;
                a.next=a2;
                a=a.next;
                list2=list2.next;
                ListNode a3=new ListNode();
                a3.val=list1.val;
                a.next=a3;
                a=a.next;
                list1=list1.next;
            }

            }
        }
        list(list1,list2,n);
    }
}