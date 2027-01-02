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
    public ListNode sortList(ListNode head) {
        if (head == null)
            return null;

        // THIS IS BRUTE SOL. WHICH IS USED TO SORT LL by using ARRAYS.
        // OverAll T.C : O(3N) + O(N logN)
        //         S.C: O(N)

        ListNode temp = head;
        int len = 0, i = 0;
        while (temp != null) { // Calculating length of LL
            len++;
            temp = temp.next;
        }

        int[] arr = new int[len];
        temp = head;
        while (temp != null) { // Storing Values of LL in Array
            arr[i++] = temp.val;
            temp = temp.next;
        }

        Arrays.sort(arr); // Sorting LL

        temp = head;
        i = 0;
        while (temp != null) { // Reassigning Sorted values into LL
            temp.val = arr[i++];
            temp = temp.next;
        }
        return head;
    }
}