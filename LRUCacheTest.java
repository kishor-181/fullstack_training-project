package com.example.lru.basic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LRUCacheTest {
    @Test
    void retrievesExistingValue() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        assertEquals("A", cache.get(1).orElseThrow());
    }

    @Test
    void returnsEmptyForMissingKey() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        assertTrue(cache.get(99).isEmpty());
    }

    @Test
    void evictsLeastRecentlyUsedEntry() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);       // 1 becomes most recently used
        cache.put(3, "C");  // 2 must be evicted
        assertTrue(cache.get(2).isEmpty());
        assertEquals("A", cache.get(1).orElseThrow());
        assertEquals("C", cache.get(3).orElseThrow());
    }

    @Test
    void updatingExistingKeyDoesNotIncreaseSize() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "Old");
        cache.put(1, "New");
        assertEquals(1, cache.size());
        assertEquals("New", cache.get(1).orElseThrow());
    }

    @Test
    void rejectsInvalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new LRUCache<>(0));
    }

    @Test
    void clearRemovesAllEntries() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.clear();
        assertEquals(0, cache.size());
        assertTrue(cache.get(1).isEmpty());
    }
}
