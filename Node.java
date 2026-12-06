package com.example.lru.basic;

/**
 * One node in the doubly linked list used by the basic LRU cache.
 */
final class Node<K, V> {
    final K key;
    V value;
    Node<K, V> previous;
    Node<K, V> next;

    Node(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
