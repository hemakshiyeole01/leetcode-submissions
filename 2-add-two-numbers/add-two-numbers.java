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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(-1);
        ListNode dummy = result;
        ListNode L1 = l1;
        ListNode L2 = l2;
        int carry = 0;
        while (L1 != null || L2 != null) {
            int sum = 0 + carry;
            if (L1 != null) {
                sum += L1.val;
                L1 = L1.next;
            }
            if (L2 != null) {
                sum += L2.val;
                L2 = L2.next;
            }
            carry = sum / 10; //gets tens place....if single digit c=0(7/10=0(quotitent))
            sum = sum % 10; //gets remainder...ones place
            dummy.next = new ListNode(sum);
            dummy = dummy.next;
        }
        if (carry != 0) {
            dummy.next = new ListNode(carry);
        }
        return result.next;
    }
}