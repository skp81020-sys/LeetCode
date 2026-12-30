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
    ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode curr=head;

        while(curr!=null){
            ListNode nextNode=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nextNode;
        }

        return prev;
    }
    public int pairSum(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;

        while(fast !=null && fast.next !=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode middle=reverse(slow);
        slow.next=null;
        int ans=0;
        while(middle !=null && head !=null){
            int sum =middle.val + head.val;
            ans=Math.max(ans,sum);
            middle=middle.next;
            head=head.next;
        }
        return ans;
    }
}