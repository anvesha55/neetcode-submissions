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
    public static ListNode reverseList(ListNode head) {
       
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        return prev;
    }
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode fast = head;
        ListNode slow = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode t2 = reverseList(slow.next);
        slow.next = null;
        
        ListNode t1 = head;
        while (t2 != null) {
            ListNode fr1 = t1.next;
            ListNode fr2 = t2.next;

            t1.next = t2; // t1 -> t2
            t2.next = fr1; // t2 -> old t1.next

            t1 = fr1;
            t2 = fr2;
        }
    }
}
