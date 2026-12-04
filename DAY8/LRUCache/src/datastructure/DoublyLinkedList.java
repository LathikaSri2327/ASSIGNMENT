package datastructure;

import model.CacheNode;

/**
 * Doubly Linked List where:
 *   - head.next  → Most Recently Used (MRU)
 *   - tail.prev  → Least Recently Used (LRU)
 *
 * Sentinel head and tail nodes eliminate null checks on every operation.
 */
public class DoublyLinkedList {

    private final CacheNode head; // dummy head (MRU side)
    private final CacheNode tail; // dummy tail (LRU side)

    public DoublyLinkedList() {
        head = new CacheNode(0, 0);
        tail = new CacheNode(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    /** Inserts a node right after the head (marks it as MRU). */
    public void addToFront(CacheNode node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    /** Detaches a node from its current position in the list. */
    public void removeNode(CacheNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    /**
     * Removes and returns the LRU node (node just before tail).
     * Returns null if the list is empty.
     */
    public CacheNode removeLRU() {
        if (head.next == tail) return null; // list is empty
        CacheNode lru = tail.prev;
        removeNode(lru);
        return lru;
    }

    /** Builds a display string from MRU → LRU for printing. */
    public String toDisplayString() {
        StringBuilder sb = new StringBuilder();
        CacheNode current = head.next;
        while (current != tail) {
            if (sb.length() > 0) sb.append(" → ");
            sb.append(current.key);
            current = current.next;
        }
        return sb.length() == 0 ? "Empty" : sb.toString();
    }
}
