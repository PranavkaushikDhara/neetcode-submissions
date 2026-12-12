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
    public void reorderList(ListNode head) {
        ListNode curr = head;
        ListNode slow=head,fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast=fast.next.next;
        }
        ListNode tail = slow.next;
        slow.next = null;
        tail = reverse(tail);

        ListNode result = head;
        boolean flag = true;
        head = head.next;
        
        while(head!=null && tail!=null){
            if(flag){
                result.next = tail;
                tail = tail.next;
            }
            else{
                result.next = head;
                head = head.next;
            }
            result = result.next;
            flag = !flag;
        }
        result.next = head!=null ? head: tail;
    }

    public ListNode reverse(ListNode node){
        ListNode curr = node;
        ListNode prev = null, next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
