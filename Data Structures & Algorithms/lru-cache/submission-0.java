class LRUCache {
    class Node {
        Node prev;
        Node next;
        int key;
        int val;

        Node() {
            prev = null;
            next = null;
        }

        Node(int key, int val) {
            this.val = val;
            this.key = key;
            prev = null;
            next = null;
        }

    }
    int cap;
    Node head = new Node(), tail = new Node();
    Map<Integer, Node> map;
    public LRUCache(int cap) {
        this.cap = cap;
        map = new HashMap<>();
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        removeNode(node);
        map.remove(key);

        addNode(node);
        map.put(key, head.next);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            Node node = map.get(key);

            removeNode(node);
            map.remove(key);
        }

        if(cap == map.size()) {
            Node lruNode = tail.prev;
            map.remove(lruNode.key);
            removeNode(lruNode);
        }

        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, head.next);
    }

    private void removeNode(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    private void addNode(Node newNode) {
        Node next = head.next;

        head.next = newNode;
        newNode.prev = head;

        newNode.next = next;
        next.prev = newNode;
    }
}
