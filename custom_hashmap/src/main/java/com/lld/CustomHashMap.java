package com.lld;

import java.util.Objects;

public class CustomHashMap<K, V> {
    Node<K, V>[] buckets;
    int size;
    int capacity;
    int threshold;

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    CustomHashMap() {
        this(DEFAULT_CAPACITY, LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    CustomHashMap(int capacity, float loadFactor) {
        buckets = (Node<K, V>[]) new Node[capacity];
        this.capacity = capacity;
        this.threshold = (int) (capacity * loadFactor);
    }

    void put(K key, V value) {
        int hash = getHash(key);
        int bucketIndex = getIndex(hash);
        if (buckets[bucketIndex] != null) {
            Node<K, V> head = buckets[bucketIndex];
            while (head != null) {
                if (head.hash == hash && head.key == key) {
                    head.value = value;
                    return;
                }
                head = head.next;
            }

            Node<K, V> node = new Node<>(hash, key, value, buckets[bucketIndex]);
            buckets[bucketIndex] = node;
            size++;
        } else {
            Node<K, V> node = new Node<>(hash, key, value, buckets[bucketIndex]);
            buckets[bucketIndex] = node;
            size++;
        }

        if (size > threshold) {
            resize();
        }
    }

    V get(K key) {
        int hash = getHash(key);
        int bucketIndex = getIndex(hash);
        if (buckets[bucketIndex] != null) {
            Node<K, V> head = buckets[bucketIndex];
            while (head != null) {
                if (head.hash == hash && Objects.equals(head.key, key)) {
                    return head.value;
                }
                head = head.next;
            }
        }
        return null;
    }

    V remove(K key) {
        int hash = getHash(key);
        int bucketIndex = getIndex(hash);
        Node<K, V> head = buckets[bucketIndex];
        if (head == null) return null;
        if (head.hash == hash && Objects.equals(key, head.key)) {
            buckets[bucketIndex] = head.next;
        }
        Node<K, V> prev = head;
        head = head.next;
        while (head != null) {
            if (head.hash == hash && Objects.equals(key, head.key)) {
                prev.next = head.next;
                size--;
                return head.value;
            }
            prev = head;
            head = head.next;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        threshold = (int) (newCapacity * LOAD_FACTOR);
        Node<K, V>[] currentNodes = buckets;
        buckets = (Node<K, V>[]) new Node[newCapacity];
        for (Node<K, V> bucket : currentNodes) {
            Node<K, V> head = bucket;
            while (head != null) {
                Node<K, V> temp = head.next;
                int hash = head.hash;
                int index = getIndex(hash);
                head.next = buckets[index];
                buckets[index] = head;
                head = temp;
            }
        }

    }


    private int getHash(K key) {
        if (key == null) return 0;
        int hash = key.hashCode();
        return hash ^ (hash >> 16);
    }

    private int getIndex(int hash) {
        return hash & (capacity - 1);
    }

    static class Node<K, V> {
        int hash;
        K key;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }

        public int getHash() {
            return hash;
        }

        public void setHash(int hash) {
            this.hash = hash;
        }

        public K getKey() {
            return key;
        }

        public void setKey(K key) {
            this.key = key;
        }

        public V getValue() {
            return value;
        }

        public void setValue(V value) {
            this.value = value;
        }

        public Node<K, V> getNext() {
            return next;
        }

        public void setNext(Node<K, V> next) {
            this.next = next;
        }
    }
}
