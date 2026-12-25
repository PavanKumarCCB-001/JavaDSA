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

    ListNode rev(ListNode node) {
        ListNode bwd = null, curr = node, fwd;
        while (curr != null) {
            fwd = curr.next;
            curr.next = bwd;
            bwd = curr;
            curr = fwd;
        }
        return bwd;
    }

    public boolean isPalindrome(ListNode head) {

        if (head.next == null || head.next == null)
            return true;

        // 1. Find Middle
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse second half
        ListNode newHead = rev(slow.next);

        // 3. Comapre using 2 pointers
        ListNode x = head, y = newHead;
        while (y != null) {
            if (x.val != y.val) {
                rev(newHead);
                return false;
            }
            x = x.next;
            y = y.next;
        }
        rev(newHead);
        return true;
    }
}