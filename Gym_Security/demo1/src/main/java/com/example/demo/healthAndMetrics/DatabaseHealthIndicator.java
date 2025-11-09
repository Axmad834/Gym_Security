package com.example.demo.healthAndMetrics;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class DatabaseHealthIndicator implements HealthIndicator {
    @Override
    public Health health(){
        boolean databaseHealth = checkDatabaseConnection();

        if (databaseHealth) {
            return Health.up()
                    .withDetail("database", "reachable")
                    .build();
        } else {
            return Health.down()
                    .withDetail("database", "not reachable")
                    .build();
        }

    }

    private boolean checkDatabaseConnection(){
        return true;
    }
}
