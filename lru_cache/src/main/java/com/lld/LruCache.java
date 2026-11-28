package com.lld;

import java.util.HashMap;
import java.util.Map;

public class LruCache<K, V> {
    Map<K, Node<K, V>> map = new HashMap<>();
    Node<K, V> head = null;
    Node<K, V> tail = null;
    int capacity;
    private static final int DEFAULT_CAPACITY = 10;

    LruCache() {
        this(DEFAULT_CAPACITY);
    }

    LruCache(int capacity) {
        head = new Node<>();
        tail = new Node<>();
        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
    }

    void put(K key, V value) {
        // add/update in map
        Node<K, V> current = map.get(key);
        if (current != null) {
            current.value = value;
            // remove from linkedlist'
            removeFromLinkedList(current);
            // add to front of linkedlist
            addToFrontOfLinkedList(current);
            return;
        }
        Node<K, V> node = new Node<>(key, value);
        map.put(key, node);
        addToFrontOfLinkedList(node);
        // remove from linkedlist
        // add to front of linkedlist

        if (map.size() > capacity) {
            evictFromCache();
        }
    }

    private void evictFromCache() {
        Node<K, V> node = tail.prev;
        Node<K, V> prev = node.prev;
        prev.next = tail;
        tail.prev = prev;
    }

    V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) return null;

        // remove from linkedlist'
        removeFromLinkedList(node);
        // add to front of linkedlist
        addToFrontOfLinkedList(node);
        return node.value;
    }

    private void removeFromLinkedList(Node<K, V> node) {
        Node<K, V> prev = node.prev;
        prev.next = node.next;
        node.next.prev = prev;
    }

    private void addToFrontOfLinkedList(Node<K, V> node) {
        Node<K, V> current = head.next;
        node.next = current;
        node.prev = head;
        head.next = node;
        current.prev = node;
    }

    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;
        Node<K, V> prev;

        Node() {
        }

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
