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
    public int numComponents(ListNode head, int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int ele : nums){
            map.put(ele , map.getOrDefault(ele , 0) + 1);
        }

        ListNode temp = head;

        int count = 0;
        boolean flag = false;

        while( temp != null){
            if(map.containsKey(temp.val)){
                if(!flag){
                    count++;
                    flag = true;
                }
            }
            else{
                flag = false;
            }
            temp = temp.next;
        }

        return count;
    }
}