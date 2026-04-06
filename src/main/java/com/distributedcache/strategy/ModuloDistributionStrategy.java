package com.distributedcache.strategy;

import java.util.List;
import com.distributedcache.cache.CacheNode;
import com.distributedcache.exception.NodeNotFoundException;

public class ModuloDistributionStrategy implements DistributionStrategy {

    @Override
    public CacheNode getNodeForKey(String key, List<CacheNode> nodes) {
        if (nodes.isEmpty()) {
            throw new NodeNotFoundException("No cache nodes available.");
        }
        int index = Math.abs(key.hashCode()) % nodes.size();
        return nodes.get(index);
    }
}
