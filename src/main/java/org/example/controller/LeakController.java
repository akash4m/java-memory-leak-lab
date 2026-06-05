package org.example.controller;

import org.example.service.MemoryLeakService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LeakController {

    private final MemoryLeakService service;

    public LeakController(MemoryLeakService service) {
        this.service = service;
    }

    @GetMapping("/leak")
    public String causeLeak(@RequestParam(defaultValue = "20") int mb) {
        service.causeMemoryLeak(mb);
        return "Allocated " + mb + "MB. Total objects in cache: " + service.getCacheSize();
    }

    @GetMapping("/status")
    public String getStatus() {
        Runtime rt = Runtime.getRuntime();
        long usedMB = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        return String.format("""
                📊 Memory Status:
                Used Memory     : %d MB
                Total Memory    : %d MB
                Max Memory      : %d MB
                Cache Objects   : %d
                """,
                usedMB,
                rt.totalMemory() / (1024*1024),
                rt.maxMemory() / (1024*1024),
                service.getCacheSize());
    }

    @GetMapping("/clear")
    public String clearCache() {
        service.clearCache();
        return "Cache cleared successfully!";
    }
}