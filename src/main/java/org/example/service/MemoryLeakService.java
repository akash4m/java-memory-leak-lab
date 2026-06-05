package org.example.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemoryLeakService {

    // === MEMORY LEAK SOURCE ===
    private static final List<byte[]> memoryLeakCache = new ArrayList<>();

    public void causeMemoryLeak(int sizeInMB) {
        try {
            byte[] data = new byte[sizeInMB * 1024 * 1024]; // Allocate memory
            memoryLeakCache.add(data); // Never removed → Leak!
            
            System.out.println("✅ Allocated " + sizeInMB + "MB. Total cached objects: " + 
                             memoryLeakCache.size());
        } catch (OutOfMemoryError e) {
            System.err.println("💥 OutOfMemoryError occurred!");
            throw e;
        }
    }

    public int getCacheSize() {
        return memoryLeakCache.size();
    }

    public long getCacheMemoryUsageMB() {
        return memoryLeakCache.size() * 10; // Approximate
    }

    // Method to clear leak (for fixing)
    public void clearCache() {
        memoryLeakCache.clear();
        System.out.println("🧹 Cache cleared!");
    }
}