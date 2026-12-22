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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int cnt=0;
        ListNode temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int frontnode=cnt-n+1;
        if(cnt==1 && n==1){
            return null;
        }
        else if(frontnode==1){
            ListNode temp2=head;
            head=head.next;
            return head;
        }
        else if(frontnode==cnt){
            ListNode temp3=head;
            while(temp3.next.next!=null){
                temp3=temp3.next;
            }
            temp3.next=null;
            return head;
        }
        else{
            ListNode t=head;
            ListNode prev=null;
            int c=0;
            while(t!=null){
                c++;
                if(c==frontnode){
                    prev.next=prev.next.next;
                    break;
                }
                prev=t;
                t=t.next;
            }
            
            return head;



        }

    }
}
