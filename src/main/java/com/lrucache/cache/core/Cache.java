package com.lrucache.cache.core;

import com.lrucache.cache.eviction.CacheEvictionStrategy;
import com.lrucache.cache.storage.CacheStorage;

/*I have used interfaces to achieve loose coupling and flexibility. I separated storage management from eviction logic because both are independent responsibilities.
CacheStorage defines the contract for storing and retrieving data, whereas CacheEvictionStrategy defines the contract for deciding which element should be evicted.
This allows me to change the storage implementation or eviction policy without modifying the main Cache class. For example, I can switch from LRU to FIFO by providing a different strategy implementation. */

public class Cache {
    public CacheStorage storage;
    public CacheEvictionStrategy evictionStrategy;

    public Cache(CacheStorage storage, CacheEvictionStrategy evictionStrategy) {
        this.storage = storage;
        this.evictionStrategy = evictionStrategy;
    }

    public String get(String key) {
        String value = this.storage.get(key);
        this.evictionStrategy.keyAccessed(key);
        return value;
    }

    public void put(String key, String value) {
        if (this.storage.isFull() && this.storage.get(key) == null) {
            String evictedKey = this.evictionStrategy.evictKey();
            this.storage.remove(evictedKey);
        }
        this.storage.put(key, value);
        this.evictionStrategy.keyAccessed(key);
    }
}
