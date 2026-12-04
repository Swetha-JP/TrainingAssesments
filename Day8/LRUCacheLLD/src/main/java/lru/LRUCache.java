package lru;

import java.util.HashMap;
import java.util.Map;

/** LRU cache with O(1) average-time get and put operations. Not thread-safe. */
public class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> cache;
    private final DoublyLinkedList usageOrder;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Cache capacity must be greater than zero");
        }
        this.capacity = capacity;
        this.cache = new HashMap<Integer, Node>();
        this.usageOrder = new DoublyLinkedList();
    }

    /** Returns -1 if the key is absent; a successful get updates usage order. */
    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) return -1;
        usageOrder.moveToFront(node);
        return node.value;
    }

    /** Inserts or updates a key, evicting the least recently used entry if needed. */
    public void put(int key, int value) {
        Node existing = cache.get(key);
        if (existing != null) {
            existing.value = value;
            usageOrder.moveToFront(existing);
            return;
        }

        Node node = new Node(key, value);
        cache.put(key, node);
        usageOrder.addFirst(node);

        if (cache.size() > capacity) {
            Node evicted = usageOrder.removeLast();
            if (evicted != null) cache.remove(evicted.key);
        }
    }

    public int size() {
        return cache.size();
    }

    public int getCapacity() {
        return capacity;
    }

    /** Shows entries from most recently used to least recently used. */
    public String display() {
        return usageOrder.display();
    }
}
