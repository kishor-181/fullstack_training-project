package com.example.lru.advanced;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Advanced LRU cache with thread-safe public operations and cache statistics.
 *
 * All public methods are synchronized, so each operation is atomic with respect
 * to other calls on this cache instance. Average get/put time remains O(1).
 */
public class AdvancedLRUCache<K, V> {
    private static final class Entry<K, V> {
        private final K key;
        private V value;
        private Entry<K, V> previous;
        private Entry<K, V> next;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<K, Entry<K, V>> entries = new HashMap<>();
    private final Entry<K, V> head = new Entry<>(null, null);
    private final Entry<K, V> tail = new Entry<>(null, null);

    private long hits;
    private long misses;
    private long evictions;

    public AdvancedLRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public synchronized Optional<V> get(K key) {
        Entry<K, V> entry = entries.get(key);
        if (entry == null) {
            misses++;
            return Optional.empty();
        }
        hits++;
        moveToFront(entry);
        return Optional.ofNullable(entry.value);
    }

    public synchronized void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        Entry<K, V> existing = entries.get(key);
        if (existing != null) {
            existing.value = value;
            moveToFront(existing);
            return;
        }

        Entry<K, V> entry = new Entry<>(key, value);
        entries.put(key, entry);
        addFirst(entry);

        if (entries.size() > capacity) {
            Entry<K, V> removed = removeLast();
            entries.remove(removed.key);
            evictions++;
        }
    }

    public synchronized boolean containsKey(K key) {
        return entries.containsKey(key);
    }

    public synchronized int size() {
        return entries.size();
    }

    public int capacity() {
        return capacity;
    }

    public synchronized long hitCount() {
        return hits;
    }

    public synchronized long missCount() {
        return misses;
    }

    public synchronized long evictionCount() {
        return evictions;
    }

    public synchronized double hitRate() {
        long lookups = hits + misses;
        return lookups == 0 ? 0.0 : (double) hits / lookups;
    }

    public synchronized void clear() {
        entries.clear();
        head.next = tail;
        tail.previous = head;
        hits = 0;
        misses = 0;
        evictions = 0;
    }

    private void moveToFront(Entry<K, V> entry) {
        unlink(entry);
        addFirst(entry);
    }

    private void addFirst(Entry<K, V> entry) {
        entry.previous = head;
        entry.next = head.next;
        head.next.previous = entry;
        head.next = entry;
    }

    private void unlink(Entry<K, V> entry) {
        entry.previous.next = entry.next;
        entry.next.previous = entry.previous;
        entry.previous = null;
        entry.next = null;
    }

    private Entry<K, V> removeLast() {
        if (tail.previous == head) {
            return null;
        }
        Entry<K, V> leastRecentlyUsed = tail.previous;
        unlink(leastRecentlyUsed);
        return leastRecentlyUsed;
    }
}
