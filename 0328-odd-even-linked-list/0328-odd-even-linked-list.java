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
    public ListNode oddEvenList(ListNode head) {
        ListNode newhead=new ListNode(100);
        ListNode tn=newhead;
        int i=1;
        // add Odd Numbers 
        ListNode temp=head;
        while(temp !=null){
            if(i % 2 !=0){
                ListNode n=new ListNode(temp.val);
                tn.next=n;
                tn=n;
            }
             i++;
            temp=temp.next;
        }

         i=1;
        // add Odd Numbers 
          temp=head;
        while(temp !=null){
            if(i % 2 ==0){
                ListNode n=new ListNode(temp.val);
                tn.next=n;
                tn=n;
            }
             i++;
            temp=temp.next;
        }
        return newhead.next;
    }
}