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
    public ListNode swapNodes(ListNode head, int k) {
        int len = 0, i = 0;
        ListNode temp = head;

        // 1. Calculate the length of LL
        while (temp != null) {
            len++;
            temp = temp.next;
        }

        // 2. Traverse through LL and store it's values in Array
        temp = head;
        int[] arr = new int[len];
        while (temp != null) {
            arr[i] = temp.val;
            i++;
            temp = temp.next;
        }

        // 3. Perform Swapping in the Array
        for (int l = 0, r = arr.length - 1; l < arr.length; l++, r--) {
            int lpos = l + 1;
            if (lpos == k) {
                int x = arr[l];
                arr[l] = arr[r];
                arr[r] = x;
                break;
            }
        }

        // 4. Update the Values of Node in LL with the values in the array
        temp = head;
        i = 0;
        while (temp != null) {
            temp.val = arr[i];
            i++;
            temp = temp.next;
        }
        return head;
    }
}