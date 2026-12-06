package com.example.lru.advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdvancedLRUCacheTest {
    @Test
    void tracksHitsMissesAndEvictions() {
        AdvancedLRUCache<Integer, String> cache = new AdvancedLRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        assertEquals("A", cache.get(1).orElseThrow()); // hit
        cache.put(3, "C");                            // eviction of key 2
        assertTrue(cache.get(2).isEmpty());           // miss
        assertEquals(1, cache.hitCount());
        assertEquals(1, cache.missCount());
        assertEquals(1, cache.evictionCount());
        assertEquals(0.5, cache.hitRate());
    }

    @Test
    void updatesExistingEntry() {
        AdvancedLRUCache<String, Integer> cache = new AdvancedLRUCache<>(1);
        cache.put("score", 10);
        cache.put("score", 20);
        assertEquals(1, cache.size());
        assertEquals(20, cache.get("score").orElseThrow());
        assertEquals(0, cache.evictionCount());
    }

    @Test
    void clearAlsoResetsStatistics() {
        AdvancedLRUCache<Integer, Integer> cache = new AdvancedLRUCache<>(1);
        cache.put(1, 10);
        cache.get(1);
        cache.get(2);
        cache.clear();
        assertEquals(0, cache.size());
        assertEquals(0, cache.hitCount());
        assertEquals(0, cache.missCount());
        assertEquals(0, cache.evictionCount());
    }

    @Test
    void rejectsNullKey() {
        AdvancedLRUCache<String, Integer> cache = new AdvancedLRUCache<>(2);
        assertThrows(IllegalArgumentException.class, () -> cache.put(null, 1));
    }
}
