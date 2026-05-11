package com.timetable.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// DataSeeder is disabled — data is now managed manually via the web UI
// and persisted in Oracle Database.
// Reference: see sample_data.md for example input data.
@Component
public class DataSeeder implements CommandLineRunner {
    @Override
    public void run(String... args) {
        // No auto-seeding — database is persistent (Oracle XE)
    }
}
