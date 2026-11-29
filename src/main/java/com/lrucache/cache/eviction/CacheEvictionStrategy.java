package com.lrucache.cache.eviction;

public interface CacheEvictionStrategy {
    void keyAccessed(String key);

    String evictKey();
}
