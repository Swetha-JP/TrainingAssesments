package lru;

/** Keeps nodes ordered from most recently used to least recently used. */
class DoublyLinkedList {
    private final Node head = new Node(-1, -1);
    private final Node tail = new Node(-1, -1);

    DoublyLinkedList() {
        head.next = tail;
        tail.prev = head;
    }

    void addFirst(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }

    void moveToFront(Node node) {
        remove(node);
        addFirst(node);
    }

    Node removeLast() {
        if (tail.prev == head) return null;
        Node node = tail.prev;
        remove(node);
        return node;
    }

    String display() {
        StringBuilder result = new StringBuilder();
        Node current = head.next;
        while (current != tail) {
            if (result.length() > 0) result.append(" -> ");
            result.append(current.key).append(":").append(current.value);
            current = current.next;
        }
        return result.length() == 0 ? "(empty)" : result.toString();
    }
}
