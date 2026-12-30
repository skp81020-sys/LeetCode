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

        ListNode odd=new  ListNode(100);
        ListNode even=new  ListNode(100);
        ListNode  ans=odd;
        int i=1;
        ListNode evenHead = even;
        while(head !=null){
            ListNode newNode=new ListNode(head.val);
            if(i %2==0){
                even.next=newNode;
                even=even.next;
            }else {
                odd.next=newNode;
                odd=odd.next;
            }

            head=head.next;
            i++;
        }
        odd.next=evenHead.next;

        return ans.next;

    }
}