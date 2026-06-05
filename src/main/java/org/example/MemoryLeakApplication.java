package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MemoryLeakApplication {

    public static void main(String[] args) {
        SpringApplication.run(MemoryLeakApplication.class, args);
        System.out.println("🚀 Memory Leak Lab started! Hit /api/leak to create memory pressure.");
    }
}