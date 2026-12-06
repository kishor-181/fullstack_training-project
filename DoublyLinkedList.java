package com.example.lru.basic;

/**
 * Maintains usage order: most recently used near the head,
 * least recently used near the tail.
 *
 * Sentinel nodes simplify insertion and removal at the ends.
 */
final class DoublyLinkedList<K, V> {
    private final Node<K, V> head = new Node<>(null, null);
    private final Node<K, V> tail = new Node<>(null, null);

    DoublyLinkedList() {
        head.next = tail;
        tail.previous = head;
    }

    void addFirst(Node<K, V> node) {
        node.previous = head;
        node.next = head.next;
        head.next.previous = node;
        head.next = node;
    }

    void remove(Node<K, V> node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
        node.previous = null;
        node.next = null;
    }

    void moveToFront(Node<K, V> node) {
        remove(node);
        addFirst(node);
    }

    Node<K, V> removeLast() {
        if (tail.previous == head) {
            return null;
        }
        Node<K, V> leastRecentlyUsed = tail.previous;
        remove(leastRecentlyUsed);
        return leastRecentlyUsed;
    }
}
