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
    public void reorderList(ListNode head) {
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode right=slow.next;
        slow.next=null;
        right=reverse(right);
        ListNode left=head;
        merge(left,right);
    }
    ListNode reverse(ListNode head){
        ListNode curr=head,prev=null;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    void merge(ListNode p1, ListNode p2){
        ListNode head=p1;
        while(p2!=null){
            ListNode p1Next=p1.next;
            ListNode p2Next=p2.next;
            p1.next=p2;
            p2.next=p1Next;
            p1=p1Next;
            p2=p2Next;
        }
        return;
    }
}