package com.example.lru.basic;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Basic LRU cache.
 *
 * get and put both run in O(1) average time.
 * This class is not thread-safe.
 */
public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> cache;
    private final DoublyLinkedList<K, V> usageOrder;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.usageOrder = new DoublyLinkedList<>();
    }

    /**
     * Returns the value and marks the key as most recently used.
     * Optional.empty() represents a cache miss.
     */
    public Optional<V> get(K key) {
        Node<K, V> node = cache.get(key);
        if (node == null) {
            return Optional.empty();
        }
        usageOrder.moveToFront(node);
        return Optional.ofNullable(node.value);
    }

    /**
     * Inserts or updates an entry. If full, evicts the least recently used entry.
     */
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        Node<K, V> existing = cache.get(key);
        if (existing != null) {
            existing.value = value;
            usageOrder.moveToFront(existing);
            return;
        }

        Node<K, V> node = new Node<>(key, value);
        cache.put(key, node);
        usageOrder.addFirst(node);

        if (cache.size() > capacity) {
            Node<K, V> removed = usageOrder.removeLast();
            cache.remove(removed.key);
        }
    }

    public int size() {
        return cache.size();
    }

    public int capacity() {
        return capacity;
    }

    public boolean containsKey(K key) {
        return cache.containsKey(key);
    }

    public void clear() {
        cache.clear();
        // Replacing the list is unnecessary; remove entries through eviction.
        while (usageOrder.removeLast() != null) {
            // Keep the map and list empty together.
        }
    }
}
