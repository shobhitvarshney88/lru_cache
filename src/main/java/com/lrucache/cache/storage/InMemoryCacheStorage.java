package com.lrucache.cache.storage;

import java.util.HashMap;

public class InMemoryCacheStorage implements CacheStorage {
    HashMap<String, String> cacheMap;
    public int capacity;

    public InMemoryCacheStorage(int capacity) {
        this.capacity = capacity;
        this.cacheMap = new HashMap<>(capacity);
    }

    @Override
    public String get(String key) {
        return cacheMap.get(key);
    }

    @Override
    public void put(String key, String value) {
        cacheMap.put(key, value);
    }

    @Override
    public boolean isFull() {
        return this.cacheMap.size() == this.capacity;
    }

    @Override
    public void remove(String key) {
        cacheMap.remove(key);
    }

}
