package com.lrucache.cache.eviction;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class LRUEvictionStrategy implements CacheEvictionStrategy {

    private Deque<String> orderedList;
    private Set<String> keySet;

    public LRUEvictionStrategy() {
        this.orderedList = new LinkedList<>();
        this.keySet = new HashSet<>();
    }

    @Override
    public String evictKey() {
        String keyToEvict = this.orderedList.removeFirst();
        this.keySet.remove(keyToEvict);
        return keyToEvict;
    }

    @Override
    public void keyAccessed(String key) {
        if(this.keySet.contains(key)) {
            this.orderedList.remove(key);
        }
        this.orderedList.addLast(key);
        this.keySet.add(key);
        
    }

}
