package com.example.lru;

import com.example.lru.basic.LRUCache;
import com.example.lru.advanced.AdvancedLRUCache;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Basic LRU Cache ===");
        LRUCache<Integer, String> basicCache = new LRUCache<>(2);
        basicCache.put(1, "One");
        basicCache.put(2, "Two");
        System.out.println("get(1): " + basicCache.get(1).orElse("Not found"));
        basicCache.put(3, "Three"); // Evicts key 2
        System.out.println("get(2): " + basicCache.get(2).orElse("Not found"));
        System.out.println("get(3): " + basicCache.get(3).orElse("Not found"));

        System.out.println("\n=== Advanced LRU Cache ===");
        AdvancedLRUCache<String, Integer> advancedCache = new AdvancedLRUCache<>(2);
        advancedCache.put("A", 100);
        advancedCache.put("B", 200);
        advancedCache.get("A");
        advancedCache.put("C", 300); // Evicts B
        advancedCache.get("B");      // Cache miss
        advancedCache.get("C");

        System.out.println("Size: " + advancedCache.size());
        System.out.println("Hits: " + advancedCache.hitCount());
        System.out.println("Misses: " + advancedCache.missCount());
        System.out.println("Evictions: " + advancedCache.evictionCount());
        System.out.printf("Hit rate: %.2f%%%n", advancedCache.hitRate() * 100);
    }
}
