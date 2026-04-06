package com.distributedcache.strategy;

import java.util.Map;
import com.distributedcache.model.CacheEntry;

public interface EvictionPolicy {

    void onAccess(String key);

    void onInsert(String key);

    String pickEvictionCandidate(Map<String, CacheEntry> store);
}
