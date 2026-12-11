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
        int cnt = 0;
        while(temp != null){
            cnt++;
            temp = temp.next;
        }
        if(cnt == 1){
            return null;
        }
        if(cnt == n){
            ListNode q = head.next;
            head.next = null;
            head = q;
            return head;
        }
        ListNode t = head;
        for(int i = 0; i<cnt-n-1 ; i++){
            t= t.next;
        }
        ListNode p = t.next;
        t.next = p.next;
        p.next = null;
        return head;
    }
}