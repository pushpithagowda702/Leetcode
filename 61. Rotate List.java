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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k == 0) return head;
        ListNode tail = head;
        int len = 1;
        while(tail.next != null) {
            tail = tail.next;
            len++;
        }
        k = k % len;
        if(k == 0) return head;
        int i = len - k;
        ListNode dummy = head;
        while(i > 1 && dummy != null) {
            dummy = dummy.next;
            i--;
        }
        ListNode sol = dummy.next;
        dummy.next = null;
        tail.next = head;
        return sol;
    }
}