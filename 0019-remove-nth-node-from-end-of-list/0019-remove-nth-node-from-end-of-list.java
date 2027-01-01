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

        if (n == 1 && head.next == null)
            return null;

        int c = 0, r;
        ListNode temp = head;
        while (temp != null) {
            c++;
            temp = temp.next;
        }

        if (c == n) // If head is the node needs to be deleted.
            return head.next;

        r = c - n; // 2 - 1 = 1
        temp = head;
        while (temp != null) {
            r--; // 0
            if (r == 0) {
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
}