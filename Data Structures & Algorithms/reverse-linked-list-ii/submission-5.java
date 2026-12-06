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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode leftPrevious = dummy;
        ListNode current = head;
        
        for (int index = 0; index < left - 1; index++) {
           leftPrevious = current;
           current = current.next;
        }

        ListNode previous = null;
        for (int index = 0; index < right - left + 1; index++) {
            ListNode temp = current.next;
            current.next = previous;
            previous = current;
            current = temp;
        }

        leftPrevious.next.next = current;
        leftPrevious.next = previous;

        return dummy.next;
    }
}