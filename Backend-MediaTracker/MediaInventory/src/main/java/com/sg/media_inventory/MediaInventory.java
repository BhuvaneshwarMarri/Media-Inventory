package com.sg.media_inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = {"com.sg.*"})
public class MediaInventory {
    public static void main(String[] args) {
        SpringApplication.run(MediaInventory.class, args);
    }
}
