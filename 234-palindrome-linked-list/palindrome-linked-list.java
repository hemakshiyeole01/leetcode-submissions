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
    public boolean isPalindrome(ListNode head) {

        //find the middle of the list (slow is middile)
        ListNode s=head;
        ListNode f=head;
        while(f!=null && f.next!=null){
            s=s.next;
            f=f.next.next;
        }

        //divide the list in 2 parts 
        ListNode L1=head;
        ListNode L2=s;

        // reverse the secondlist
        ListNode prev=null;
        ListNode curr=L2;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        L2=prev;

        //iterate through both list and compare to find palindrome
        while(L2!=null){
            if(L1.val != L2.val){
                return false;
            }
            L1=L1.next;
            L2=L2.next;
        }
        return true;
    }
}