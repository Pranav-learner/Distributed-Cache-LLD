package com.distributedcache.strategy;

import java.util.Map;
import com.distributedcache.model.CacheEntry;

public class LRUEvictionPolicy implements EvictionPolicy {

    @Override
    public void onAccess(String key) {
    }

    @Override
    public void onInsert(String key) {
    }

    @Override
    public String pickEvictionCandidate(Map<String, CacheEntry> store) {
        if (store.isEmpty()) {
            return null;
        }

        String leastRecentlyUsedKey = null;
        long oldestAccessTime = Long.MAX_VALUE;

        for (Map.Entry<String, CacheEntry> entry : store.entrySet()) {
            if (entry.getValue().getLastAccessedMillis() < oldestAccessTime) {
                oldestAccessTime = entry.getValue().getLastAccessedMillis();
                leastRecentlyUsedKey = entry.getKey();
            }
        }

        return leastRecentlyUsedKey;
    }
}
