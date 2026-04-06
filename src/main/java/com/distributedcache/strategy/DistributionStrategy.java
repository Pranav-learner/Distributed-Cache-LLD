package com.distributedcache.strategy;

import java.util.List;
import com.distributedcache.cache.CacheNode;

public interface DistributionStrategy {

    CacheNode getNodeForKey(String key, List<CacheNode> nodes);
}
