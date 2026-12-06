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

        if (head == null) {
            return null;
        }

        HashMap<Node, Node> map = new HashMap<>();

        Node curr = head;

        // Step 1: Create copies of all nodes
        while (curr != null) {

            map.put(curr, new Node(curr.val));

            curr = curr.next;
        }

        curr = head;

        // Step 2: Connect next and random pointers
        while (curr != null) {

            Node clone = map.get(curr);

            clone.next = map.get(curr.next);

            clone.random = map.get(curr.random);

            curr = curr.next;
        }

        return map.get(head);
    }
}
