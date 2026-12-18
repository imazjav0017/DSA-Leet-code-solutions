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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode curr=head,prev=dummy;
        while(true){
            ListNode kThNode=getKthNode(curr,k);
            if(kThNode==null)
                break;
            ListNode groupNext=kThNode.next;
            ListNode groupPrev=prev;
            ListNode start=curr,before=null;
            for(int i=0;i<k;i++){
                ListNode next=start.next; //2,3
                start.next=before;//1->null,2->1
                before=start;//1,2
                start=next;//2,3
            }
            groupPrev.next=kThNode;
            curr.next=groupNext;
            prev=curr;
            curr=groupNext;
        }
        return dummy.next;
    }
    ListNode getKthNode(ListNode head,int k){
        for(int i=0;i<k-1 && head!=null;i++){
            head=head.next;
        }
        return head;
    }
}