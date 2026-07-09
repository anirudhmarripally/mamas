package com.Util;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CacheScheduler {

	@CacheEvict(value = "menuCache", allEntries = true)
	@Scheduled(fixedRate = 600000) // Evicts cache every 10 minutes
	public void evictAllCacheAtIntervals() {
		System.out.println("Cache evicted at: " + java.time.LocalDateTime.now());
		// This method will automatically evict the cache at the specified interval
		// You can also add any additional logic if required
	}

}
