class Node {
    int key, value;
    Node next, prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    int cap;
    Map<Integer, Node> map = new HashMap<>();
    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    public LRUCache(int capacity) {
        this.cap = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node n = map.get(key);
        if (n == null) {
            return -1;
        }
        moveFront(n);
        return n.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node existing = map.get(key);
            existing.value = value;
            moveFront(existing);
            return;
        }
        if (map.size() == cap) {
            Node lru = tail.prev;
            delete(lru);
            map.remove(lru.key);
        }
        Node n = new Node(key, value);
        addFirst(n);
        map.put(key, n);
    }

    void addFirst(Node n) {
        Node MRU = head.next;
        n.next = MRU;
        MRU.prev = n;
        head.next = n;
        n.prev = head;
    }

    void delete(Node n) {
        Node np = n.prev;
        Node nn = n.next;

        np.next = nn;
        nn.prev = np;

        n.next = null;
        n.prev = null;
    }

    void moveFront(Node n) {
        delete(n);
        addFirst(n);
    }
}
