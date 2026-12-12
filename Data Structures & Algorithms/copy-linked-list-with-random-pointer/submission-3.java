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
    Map<Node, Node> map = new HashMap<>();
    public Node copyRandomList(Node head) {
        if (head == null)
            return null;
        // if (map.containsKey(head)) {
        //     return map.get(head);
        // }
        Node temp = head;

        while (temp != null) {
            Node copy = new Node(temp.val);
            map.put(temp, copy);
            temp = temp.next;
        }

        temp = head;

        while(temp != null) {
            map.get(temp).next = map.get(temp.next);
            map.get(temp).random = map.get(temp.random);
            temp = temp.next;
        }
        return map.get(head);
    }
}
