package model;

/**
 * Represents a single node in the doubly linked list.
 * Stores the key (for reverse lookup during eviction) and value.
 */
public class CacheNode {

    public int key;
    public int value;
    public CacheNode prev;
    public CacheNode next;

    public CacheNode(int key, int value) {
        this.key = key;
        this.value = value;
    }
}
