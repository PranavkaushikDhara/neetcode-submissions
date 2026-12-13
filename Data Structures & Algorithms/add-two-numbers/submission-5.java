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
        int carry = 0;
        ArrayList<ListNode> nodes= new ArrayList();
        while (l1!=null && l2!=null){
            int sum = l1.val+l2.val+carry;
            ListNode newNode = new ListNode(sum%10);
            nodes.add(newNode);
            carry = sum/10;
            l1 = l1.next;
            l2 = l2.next;
        }
        if(!(l1==null && l2==null)){
            while(l2!=null){
                int sum = l2.val + carry;
                ListNode newNode = new ListNode(sum%10);
                nodes.add(newNode);
                carry = sum/10;
                l2 = l2.next;
            }
            while(l1!=null){
                int sum = l1.val + carry;
                ListNode newNode = new ListNode(sum%10);
                nodes.add(newNode);
                carry = sum/10;
                l1 = l1.next;
            }
        }
        if(carry > 0){
            ListNode newNode = new ListNode(carry);
            nodes.add(newNode);
        }

        ListNode head = nodes.get(0), curr = head;
        for(int i=0;i<nodes.size()-1;i++){
            curr.next = nodes.get(i+1);
            curr = curr.next;
        }
        return head;

    }
}
