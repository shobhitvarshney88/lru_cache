package com.lrucache;
import com.lrucache.cache.core.Cache;
import com.lrucache.cache.storage.CacheStorage;
import com.lrucache.cache.storage.InMemoryCacheStorage;
import com.lrucache.cache.eviction.CacheEvictionStrategy;
import com.lrucache.cache.eviction.LRUEvictionStrategy;

public class LRUCache 
{
    public static void main( String[] args )
    {
        int capacity = 3;
        CacheStorage storage = new InMemoryCacheStorage(capacity);
        CacheEvictionStrategy evictionStrategy = new LRUEvictionStrategy();

        Cache cache = new Cache(storage, evictionStrategy);

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        cache.put("key3", "value3");
        cache.put("key2", "value5");

        System.out.println("Cache after adding 3 items: " + cache.get("key1") + ", " + cache.get("key2") + ", " + cache.get("key3"));
    }
}
