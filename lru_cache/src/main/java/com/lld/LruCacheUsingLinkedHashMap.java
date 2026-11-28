package com.lld;

import java.util.LinkedHashMap;
import java.util.Map;

public class LruCacheUsingLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    int capacity;

    LruCacheUsingLinkedHashMap(int capacity) {
        super(capacity, 0.75f, true);

        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
