package com.lrucache.cache.storage;

import java.util.HashMap;

public class InMemoryCacheStorage implements CacheStorage {
    HashMap<String, String> cacheMap;
    public int capacity;

    public InMemoryCacheStorage(int capacity) {
        this.capacity = capacity;
        this.cacheMap = new HashMap<>(capacity);
    }

    @override
    public String get(String key) {
        return cacheMap.get(key);
    }

    public void put(String key, String value) {
        cacheMap.put(key, value);
    }

    @override
    public boolean isFull() {
        return this.cacheMap.size() == this.capacity;
    }

    public void remove(String key) {
        cacheMap.remove(key);
    }

}
