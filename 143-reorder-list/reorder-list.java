class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        // 1. Find the middle of the list
        ListNode s = head;
        ListNode f = head;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }

        // 2. Split the list and reverse the second half (starting after s)
        ListNode prev = null;
        ListNode curr = s.next;
        s.next = null; // Cut the link between first half and second half

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next; // Move to saved 'next', NOT 'curr.next'
        }

        // 3. Merge both halves alternately
        ListNode L1 = head;
        ListNode L2 = prev;
        while (L1 != null && L2 != null) {
            ListNode n1 = L1.next;
            ListNode n2 = L2.next;

            L1.next = L2;
            L2.next = n1;

            L1 = n1;
            L2 = n2;
        }
    }
}
