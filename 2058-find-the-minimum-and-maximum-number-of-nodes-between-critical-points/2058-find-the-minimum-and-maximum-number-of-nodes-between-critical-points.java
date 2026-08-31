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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] res = new int[2];

        if(head.next.next == null){
            return new int[]{-1, -1};
        }

        int min = Integer.MAX_VALUE;

        int i = 1;

        ListNode temp = head;
        int first = 0;
        int last = 0;

        while(temp.next.next != null){

            if((temp.val > temp.next.val && temp.next.next.val > temp.next.val) || (temp.val < temp.next.val && temp.next.next.val < temp.next.val) ){
                if(first == 0) first = i;
                else min = Math.min(min , i - last);
                last = i;
            }
            i++;
            temp = temp.next;
        }

        if(last == first) return new int[]{-1, -1};

        return new int[]{min, last - first};

    }
}