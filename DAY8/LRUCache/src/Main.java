import service.LRUCache;

public class Main {

    public static void main(String[] args) {

        // ── Test 1: Basic put/get + eviction ─────────────────────────────────
        System.out.println("=== Test 1: Basic Operations & Eviction ===");
        LRUCache cache = new LRUCache(3);

        System.out.println("\nInitial:");
        cache.displayCache();

        cache.put(1, 10);
        System.out.println("\nAfter put(1, 10):");
        cache.displayCache();

        cache.put(2, 20);
        System.out.println("\nAfter put(2, 20):");
        cache.displayCache();

        cache.put(3, 30);
        System.out.println("\nAfter put(3, 30):");
        cache.displayCache();

        cache.get(1);
        System.out.println("\nAfter get(1):");
        cache.displayCache();

        System.out.println();
        cache.put(4, 40); // should evict key 2
        System.out.println("After put(4, 40):");
        cache.displayCache();
        // Expected: 4 → 1 → 3

        // ── Test 2: Get evicted key ───────────────────────────────────────────
        System.out.println("\n=== Test 2: Get Evicted Key ===");
        int result = cache.get(2);
        System.out.println("get(2) = " + result); // Expected: -1

        // ── Test 3: Update existing key ───────────────────────────────────────
        System.out.println("\n=== Test 3: Update Existing Key ===");
        cache.put(1, 100);
        System.out.println("After put(1, 100) — key 1 updated and moved to MRU:");
        cache.displayCache();
        // Expected: 1 → 4 → 3, value of key 1 = 100
        System.out.println("get(1) = " + cache.get(1)); // Expected: 100

        // ── Test 4: Get non-existent key ─────────────────────────────────────
        System.out.println("\n=== Test 4: Get Non-Existent Key ===");
        System.out.println("get(999) = " + cache.get(999)); // Expected: -1

        // ── Test 5: Invalid capacity ──────────────────────────────────────────
        System.out.println("\n=== Test 5: Invalid Capacity ===");
        testInvalidCapacity(0);
        testInvalidCapacity(-5);
    }

    private static void testInvalidCapacity(int capacity) {
        try {
            new LRUCache(capacity);
            System.out.println("ERROR: Expected IllegalArgumentException for capacity=" + capacity);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for capacity=" + capacity + ": " + e.getMessage());
        }
    }
}
