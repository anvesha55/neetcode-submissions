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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    
        if(list1==null && list2==null){
            return null;
        }
        if(list1==null){
            return list2;
        }
        if(list2==null){
            return list1;
        }
        ListNode h1=list1;
        ListNode h2=list2;
        
        if(h2.val>=h1.val){
            while(h2!=null && h1!=null){
                while(h2!=null && h1.next!=null && h1.next.val<=h2.val){
                    h1=h1.next;
                }
                ListNode newnode=new ListNode(h2.val);
                ListNode fr=h1.next;
                h1.next=newnode;
                newnode.next=fr;
                h2=h2.next;
                
                

            }
        }
        else{
            while(h1!=null && h2!=null){
                while(h1!=null && h2.next!=null && h2.next.val<=h1.val){
                    h2=h2.next;
                }
                ListNode newnode=new ListNode(h1.val);
                ListNode fr=h2.next;
                h2.next=newnode;
                newnode.next=fr;
                h1=h1.next;
                
                

            }

        }
        if(list1.val>list2.val){
            return list2;
        }
        else{
            return list1;
        }
    }
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0){
            return null;
        }
        ListNode merged=null;
        for(int i=0;i<lists.length;i++){
            merged=mergeTwoLists(merged,lists[i]);
        }
        return merged;

    }
}
