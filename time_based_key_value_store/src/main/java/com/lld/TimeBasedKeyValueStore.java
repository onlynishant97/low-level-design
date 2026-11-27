package com.lld;

import java.util.*;

public class TimeBasedKeyValueStore {
    static class ValueObject {
        int value;
        long timestamp;
        long expiryTime;

        ValueObject(int value, long timestamp, long ttl) {
            this.value = value;
            this.timestamp = timestamp;
            this.expiryTime = ttl == -1
                    ? Long.MAX_VALUE
                    : Math.addExact(timestamp, ttl);
        }

        boolean isExpired(long queryTimestamp) {
            return queryTimestamp >= expiryTime;
        }
    }

    Map<Integer, NavigableMap<Long, ValueObject>> map = new HashMap<>();

    void set(int key, int value) {
        this.set(key, value, -1);
    }

    void set(int key, int value, long ttl) {
        long timestamp = System.currentTimeMillis();
        map.computeIfAbsent(key, k -> new TreeMap<>());
        if (ttl == -1) ttl = Integer.MAX_VALUE;
        ValueObject valueObject = new ValueObject(value, timestamp, ttl);
        map.get(key).put(timestamp, valueObject);
    }

    Integer get(int key, long timestamp) {
        NavigableMap<Long, ValueObject> version = map.get(key);
        if (version == null) {
            return null;
        }
        Map.Entry<Long, ValueObject> entry =
                version.floorEntry(timestamp);

        if (entry == null) {
            return null;
        }

        ValueObject valueObject = entry.getValue();

        if (valueObject.isExpired(timestamp)) {
            return null;
        }

        return valueObject.value;
    }
}
