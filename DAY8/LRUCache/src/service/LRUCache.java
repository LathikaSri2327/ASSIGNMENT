package service;

import datastructure.DoublyLinkedList;
import model.CacheNode;

import java.util.HashMap;
import java.util.Map;

/**
 * LRU Cache backed by a HashMap for O(1) lookup
 * and a DoublyLinkedList for O(1) insertion/removal.
 */
public class LRUCache {

    private final int capacity;
    private final Map<Integer, CacheNode> map;
    private final DoublyLinkedList list;

    public LRUCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be greater than 0.");
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.list = new DoublyLinkedList();
    }

    /**
     * Returns the value for the key if present, else -1.
     * Moves the accessed node to MRU position.
     */
    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        CacheNode node = map.get(key);
        moveToFront(node);
        return node.value;
    }

    /**
     * Inserts or updates a key-value pair.
     * Evicts the LRU entry if capacity is exceeded.
     */
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            CacheNode node = map.get(key);
            node.value = value;
            moveToFront(node);
        } else {
            if (map.size() == capacity) evict();
            CacheNode node = new CacheNode(key, value);
            map.put(key, node);
            list.addToFront(node);
        }
    }

    /** Displays the cache contents from MRU to LRU. */
    public void displayCache() {
        System.out.println("Cache: " + list.toDisplayString());
    }

    // ── private helpers ──────────────────────────────────────────────────────

    private void moveToFront(CacheNode node) {
        list.removeNode(node);
        list.addToFront(node);
    }

    private void evict() {
        CacheNode lru = list.removeLRU();
        if (lru != null) {
            map.remove(lru.key);
            System.out.println("Evicted key: " + lru.key);
        }
    }
}
