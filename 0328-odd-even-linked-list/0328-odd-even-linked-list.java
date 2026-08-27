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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd = head;

        if(head == null) return head;
        ListNode temp = head;
        int length = 1;

        while(temp.next != null){
            temp = temp.next;
            length++;
        }

        if(length < 3) return head;
        ListNode even = head.next;
        ListNode second = even;

        while(odd.next != null && even.next != null){
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = second;

        return head;
    }
}