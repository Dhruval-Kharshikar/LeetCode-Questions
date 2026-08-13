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
        
        ListNode temp = head;
        ListNode curr = head;
        ListNode ans = new ListNode(-1);
        ListNode first = ans;
        int currcount = 0;
        int count = 0;

        while(temp != null){
            temp = temp.next;
            count++;
        }

        while(curr != null){

            if(count - currcount != n) {
                first.next = new ListNode(curr.val); 
                first = first.next;
            }
            curr = curr.next;
            currcount++;
        }

        return ans.next;
    }
}