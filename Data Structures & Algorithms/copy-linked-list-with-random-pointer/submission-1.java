/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> randomConnections = new HashMap();
        Node curr = head;
        while(curr!=null){
            Node newNode = new Node(curr.val);
            randomConnections.put(curr,newNode);
            curr = curr.next;
        }
        curr = head;
        while(curr!=null){
            randomConnections.get(curr).next = randomConnections.get(curr.next);
            randomConnections.get(curr).random = randomConnections.get(curr.random);
            curr = curr.next;
        }

        return randomConnections.get(head);
    }
}
